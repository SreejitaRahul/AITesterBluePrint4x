# Salesforce Login — New Enterprise TestNG Framework (chap_03)

## Goal
Build a **brand-new** Selenium + Java + Maven + TestNG framework (no copy of `chap_02_Prompt_Eng/SalesforceLogin_Framework`) under `chap_03_Local_TC_generator`, automating `https://login.salesforce.com/?locale=in` with valid and invalid login cases.

Constraints: XPath-only locators; PageFactory POM; TestNG annotations (`@Test`, `@BeforeTest`, `@AfterTest`, `@BeforeMethod`, `@AfterMethod`, `@DataProvider`); structured exception handling in pages and tests; no `Thread.sleep`, no CSS/ID/name locators, no comments; external/staging URLs + credentials configurable without code edits; 1 Page Object + 2 test classes + Maven project.

## Why it's new (vs chap_02)
- Packages `com.salesforce.qa.*` (not `pages/base/utils`).
- `ThreadLocal<WebDriver>` session, fresh driver per test method (old framework shared one driver and leaked state).
- Layered config: `-D` > env > file, with `prod.url` / `staging.url` + `environment` switch.
- `@DataProvider` invalid-login matrix; screenshot captured on failure in `@AfterMethod` before quit.
- Valid-credential tests skip (`SkipException`) when creds are blank; landing assert waits for URL change + login form hidden.
- Explicit waits only (implicit timeout 0).

## Deliverables
1. `chap_03_Local_TC_generator/01_Test_Plan_CommandCode.md` — this plan persisted in repo (write first).
2. Maven project: `chap_03_Local_TC_generator/SalesforceLogin_QA_Framework/`.

## File Tree
```
SalesforceLogin_QA_Framework/
├── pom.xml
├── testng.xml
└── src/
    ├── main/java/com/salesforce/qa/
    │   ├── config/ConfigurationManager.java
    │   ├── driver/{DriverFactory,DriverSession}.java
    │   ├── exceptions/FrameworkException.java
    │   ├── pages/LoginPage.java
    │   └── support/{BrowserWait,ScreenshotManager}.java
    ├── main/resources/config.properties
    └── test/java/com/salesforce/qa/
        ├── base/BaseTest.java
        └── tests/{ValidLoginTests,InvalidLoginTests}.java
```

## Key Design
- **pom.xml**: Java 17, Selenium 4.27.0, TestNG 7.10.2, WebDriverManager 5.9.2, surefire 3.2.5 wired to `testng.xml`, compiler plugin 3.13.0.
- **testng.xml**: suite with two `<test>` blocks (`ValidLoginTests`, `InvalidLoginTests`), `parallel="false"`.
- **config.properties**: `environment=prod`, `prod.url=https://login.salesforce.com/?locale=in`, `staging.url=` (blank), `valid.username=`/`valid.password=` (blank), `invalid.username`/`invalid.password`, `remember.me`, `browser`, `headless`, timeouts (`implicit=0`, `explicit=20`, `page.load=40`).
- **ConfigurationManager**: resolves `-Dkey` → `SF_<KEY>` env var → properties; `getUrl()` honors `-Durl`/`SF_URL`, else picks `prod.url`/`staging.url` by `environment`, throws `FrameworkException` if blank; typed getters; never logs passwords.
- **DriverSession**: `ThreadLocal<WebDriver>` with `start/get/end`.
- **DriverFactory**: chrome/firefox/edge via WebDriverManager; maximize, notifications off, optional `--headless=new`; wraps failures in `FrameworkException`.
- **BrowserWait**: explicit `WebDriverWait` helpers (visible, clickable, invisible, urlContains, urlNotContains).
- **ScreenshotManager**: saves failure screenshot to `test-output/screenshots/`; swallow capture errors.
- **LoginPage**: XPath-only `@FindBy` for `//input[@id='username']`, `//input[@id='password']`, `//input[@id='Login']`, `//input[@id='rememberUn']`, `//div[@id='error']`, forgot-password link; constructor `PageFactory.initElements`; actions (`enterUsername`, `enterPassword`, `toggleRememberMe`, `submit`, `login`, `loginWithRememberMe`, `waitForLoginPageClosed`) wrap failures in `FrameworkException`; queries (`isLoginFormDisplayed`, `isErrorMessageDisplayed`, `getErrorMessage`, `isRememberMeSelected`, `isForgotPasswordLinkDisplayed`) return false/empty on failure.
- **BaseTest**: `@BeforeTest` validates config; `@BeforeMethod` creates driver, starts session, navigates to URL, builds `LoginPage`; `@AfterMethod(ITestResult)` captures screenshot on failure then ends session; `@AfterTest` clears leftovers.
- **ValidLoginTests**: UI elements displayed; login with valid creds (skip if blank; asserts form closed + URL changed); remember-me login (assert checked, then login completes). `FrameworkException` caught → `Assert.fail`.
- **InvalidLoginTests**: `@DataProvider` rows — wrong creds (expect `check your username and password`), blank username (expect `username`), blank password (expect `password`), malformed username (error visible + non-empty); asserts error displayed, fragment match (case-insensitive), form still shown. Plus remember-me unchecked by default. One `@Test(dataProvider=...)` method.

## Steps
1. Write this plan to `chap_03_Local_TC_generator/01_Test_Plan_CommandCode.md`.
2. Create project skeleton (`pom.xml`, `testng.xml`, `config.properties`).
3. Add exception, config, driver, and support classes.
4. Add `LoginPage`.
5. Add `BaseTest` and the two test classes.
6. Verify build/run and fix any POM/compiler issues.

## Verification
1. `mvn -q clean test-compile` exits 0.
2. Grep: no `Thread.sleep`, `By.cssSelector`, `By.id(`, `By.name(`, or `//` comments.
3. `mvn test -Dtest=InvalidLoginTests` — 5 tests pass (Chrome + internet).
4. `mvn test -Dtest=ValidLoginTests -Dvalid.username=<u> -Dvalid.password=<p>` — valid cases pass.
5. Staging: `mvn test -Denvironment=staging -Dstaging.url=<url> -Dvalid.username=<u> -Dvalid.password=<p>` (or `-Durl=<url>`; env vars `SF_URL`, `SF_VALID_USERNAME`, `SF_VALID_PASSWORD`, `SF_ENVIRONMENT` supported).
6. `mvn clean test` runs full `testng.xml`.
7. MFA/SSO caveat: valid-login asserts are tolerant; blank creds skip valid credential tests.

## Out of Scope
ExtentReports, Log4j2, Selenium Grid/cloud, CSV/Excel data, CI config.
