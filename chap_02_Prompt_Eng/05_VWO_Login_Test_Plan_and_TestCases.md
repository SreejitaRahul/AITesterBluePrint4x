# VWO Login — Test Plan and Test Cases

Generated using `RICE_POT_example3.md` under the anti-hallucination rules defined in `chap_01_LLM_Basics/ch_01_anti_hallucination.md`.

---

## Verified Facts

Extracted only from the provided context (RICE_POT_example3.md):

- F1: Application under test is the VWO login page at `https://app.vwo.com/#/login`.
- F2: The login page has an email field, a password field, and a Sign In button.
- F3: The login page has Remember Me functionality.
- F4: The login page offers "Sign in with Google".
- F5: The login page offers "SSO Sign In".
- F6: The login page offers "Sign in with Passkey".
- F7: The login page validates empty fields, invalid email format, and wrong credentials with error messages.
- F8: The home page gives an option to start a free trial.
- F9: VWO is an AB Testing SaaS website.

## Missing / Unknown Information

- Exact error message text for each validation failure.
- Password complexity/validation rules (minimum length, allowed characters).
- Account lockout or rate-limiting behavior after repeated failed logins.
- Exact post-login redirect URL or landing page.
- Precise behavior of Remember Me (session duration, persistence mechanism).
- Exact field labels, placeholders, and button copy.
- Whether email is case-sensitive or trimmed of whitespace.
- Supported browser/device matrix and minimum viewport widths.
- Preconditions and configuration required for SSO and Passkey sign-in.
- Whether CAPTCHA or bot protection exists on the login page.
- Whether the free trial link is on the login page or home page only (context states home page).
- Exact accessibility (WCAG) requirements for the login page.

---

# Test Plan

## 1. Objective

Verify the functional correctness, UI integrity, validation behavior, security posture, compatibility, and usability of the VWO login page at `https://app.vwo.com/#/login`, covering valid and invalid login scenarios plus the alternate sign-in entry points (Google, SSO, Passkey), Remember Me, and the free trial entry point.

## 2. Scope

### In-Scope
- Email/password login with valid, invalid, and blank inputs (F2, F7).
- Field-level validation: empty fields, invalid email format, wrong credentials (F7).
- Remember Me behavior (F3).
- Entry points for Sign in with Google, SSO Sign In, and Sign in with Passkey — verified up to the point of hand-off to the respective auth flow (F4, F5, F6).
- UI element presence, labels, password masking, and tab order (F2, F3).
- Security checks on login input fields: injection strings, XSS payloads, HTTPS (F2).
- Cross-browser and responsive viewport checks (F1).
- Reachability of the "Start a free trial" option (F8).

### Out-of-Scope
- Post-login dashboard/application functionality beyond confirming a successful login redirect.
- End-to-end validation of Google, SSO provider, or Passkey authentication backends (handled by their providers).
- Password reset, account registration, and user provisioning flows.
- Performance, load, and stress testing.
- API-level testing.
- Accessibility compliance audit (no WCAG requirement was provided).

## 3. Requirements

| ID | Requirement | Source Fact |
|---|---|---|
| R1 | Login page accepts email and password and submits via Sign In | F2 |
| R2 | Login page provides Remember Me functionality | F3 |
| R3 | Login page provides Sign in with Google | F4 |
| R4 | Login page provides SSO Sign In | F5 |
| R5 | Login page provides Sign in with Passkey | F6 |
| R6 | Login page validates empty fields, invalid email format, and wrong credentials with error messages | F7 |
| R7 | Home page provides an option to start a free trial | F8 |
| R8 | Login page is reachable at `https://app.vwo.com/#/login` | F1 |

## 4. Test Strategy

- Black-box manual testing.
- Positive and negative scenarios executed for every in-scope requirement.
- Test design techniques: Equivalence Partitioning (valid/invalid credential classes), Boundary Value Analysis (empty vs. single-character vs. maximum-length input where limits are known), and Error Guessing (malformed emails, spaces, injection strings).
- Smoke suite: R8, R1, R6 (core login path).
- Regression suite: all in-scope cases on every build.
- Any behavior not defined in the context is recorded as "Inference (low confidence)" and flagged for confirmation rather than asserted as fact.

## 5. Test Environment

- Application URL: `https://app.vwo.com/#/login`
- Browsers: latest stable Chrome, Firefox, Edge (Inference (low confidence) — exact supported matrix is unknown)
- Operating systems: Windows and macOS
- Viewports: Desktop (1920×1080) and mobile (375×667)
- Test data: external valid and invalid credentials supplied per environment; placeholder values used in documented steps
- Network: internet access to the external application URL

## 6. Entry Criteria

- Login page is deployed and reachable at `https://app.vwo.com/#/login`.
- Valid and invalid test accounts/credentials are available.
- Test environment and browsers are available.

## 7. Exit Criteria

- All High-priority test cases executed.
- No open Critical/High severity defects against login, validation, or alternate sign-in entry points.
- All executed test cases have a recorded status and are mapped in the Requirement Traceability Matrix.

## 8. Risks

- External application availability and third-party auth outages (Google, SSO, Passkey) may block execution.
- Exact validation copy is unknown, so assertions may need adjustment when messages are confirmed.
- Test accounts may be locked or invalidated during execution.
- SSO and Passkey flows require environment-specific configuration that may not be available.

## 9. Assumptions

- The context listed in `RICE_POT_example3.md` accurately reflects the current login page.
- Test credentials provided by the environment are valid and active.
- Alternate sign-in options are visible on the login page as stated.
- The free trial option is reachable from the home page.

## 10. Deliverables

- This Test Plan.
- Test Cases table (below).
- Requirement Traceability Matrix (below).
- Execution status report recorded per test case.

---

# Test Cases

| TC_ID | Module | Scenario | Type | Preconditions | Test Steps | Test Data | Expected Result | Priority | Status |
|---|---|---|---|---|---|---|---|---|---|
| TC_LOGIN_001 | Login | Verify login with valid credentials | Functional | User is on the login page | 1. Enter a valid email<br>2. Enter a valid password<br>3. Click Sign In | `valid.user@example.com` / `ValidPass@123` | User is authenticated and redirected away from the login page | High | Not Executed |
| TC_LOGIN_002 | Login | Verify Remember Me persists the session | Functional | User is on the login page | 1. Enter valid email<br>2. Enter valid password<br>3. Check Remember Me<br>4. Click Sign In<br>5. Close and reopen the browser<br>6. Navigate to the login URL | `valid.user@example.com` / `ValidPass@123` | Session persists and the user is not required to log in again (Inference (low confidence) — exact persistence behavior not specified) | Medium | Not Executed |
| TC_LOGIN_003 | Login | Verify login without Remember Me | Functional | User is on the login page | 1. Enter valid email<br>2. Enter valid password<br>3. Leave Remember Me unchecked<br>4. Click Sign In<br>5. Close and reopen the browser<br>6. Navigate to the login URL | `valid.user@example.com` / `ValidPass@123` | User is required to log in again after browser restart (Inference (low confidence) — exact persistence behavior not specified) | Medium | Not Executed |
| TC_LOGIN_004 | Login | Verify Sign in with Google opens the Google auth flow | Functional | User is on the login page | 1. Click "Sign in with Google" | Not applicable | Google authentication interface is presented | High | Not Executed |
| TC_LOGIN_005 | Login | Verify SSO Sign In opens the SSO flow | Functional | User is on the login page with SSO access configured | 1. Click "SSO Sign In" | SSO domain/identifier supplied by environment | SSO authentication interface or prompt is presented | High | Not Executed |
| TC_LOGIN_006 | Login | Verify Sign in with Passkey opens the passkey prompt | Functional | User is on the login page with a registered passkey | 1. Click "Sign in with Passkey" | Registered passkey for the test account | Passkey authentication prompt is presented | High | Not Executed |
| TC_LOGIN_007 | Login | Verify the "Start a free trial" option on the home page | Functional | User is on the home page | 1. Locate the "Start a free trial" option<br>2. Click it | Not applicable | Free trial entry is presented without error | Medium | Not Executed |
| TC_LOGIN_008 | Login | Verify validation for an invalid email format | Negative | User is on the login page | 1. Enter an invalid email format<br>2. Enter a valid password<br>3. Click Sign In | `invalid-email-format` / `ValidPass@123` | Validation or error message is displayed and the user is not logged in | High | Not Executed |
| TC_LOGIN_009 | Login | Verify validation for a blank email field | Negative | User is on the login page | 1. Leave email blank<br>2. Enter a valid password<br>3. Click Sign In | `(blank)` / `ValidPass@123` | Validation or error message is displayed and the user is not logged in | High | Not Executed |
| TC_LOGIN_010 | Login | Verify validation for a blank password field | Negative | User is on the login page | 1. Enter a valid email<br>2. Leave password blank<br>3. Click Sign In | `valid.user@example.com` / `(blank)` | Validation or error message is displayed and the user is not logged in | High | Not Executed |
| TC_LOGIN_011 | Login | Verify validation when both fields are blank | Negative | User is on the login page | 1. Leave both fields blank<br>2. Click Sign In | `(blank)` / `(blank)` | Validation or error message is displayed and the user is not logged in | Medium | Not Executed |
| TC_LOGIN_012 | Login | Verify login with a valid email and wrong password | Negative | User is on the login page | 1. Enter a valid email<br>2. Enter an incorrect password<br>3. Click Sign In | `valid.user@example.com` / `WrongPass@999` | Error message is displayed and the user is not logged in | High | Not Executed |
| TC_LOGIN_013 | Login | Verify login with an unregistered email | Negative | User is on the login page | 1. Enter an unregistered email<br>2. Enter any password<br>3. Click Sign In | `unregistered.user@example.com` / `AnyPass@123` | Error message is displayed and the user is not logged in | High | Not Executed |
| TC_LOGIN_014 | Login | Verify handling of leading and trailing spaces in the email field | Negative | User is on the login page | 1. Enter a valid email with leading and trailing spaces<br>2. Enter a valid password<br>3. Click Sign In | `  valid.user@example.com  ` / `ValidPass@123` | Behavior is consistent with the application's trimming rule (Inference (low confidence) — trimming behavior not specified); no unhandled error is shown | Medium | Not Executed |
| TC_LOGIN_015 | Login | Verify password is case-sensitive | Negative | User is on the login page | 1. Enter a valid email<br>2. Enter the valid password with altered case<br>3. Click Sign In | `valid.user@example.com` / `VALIDPASS@123` | Error message is displayed and the user is not logged in (Inference (low confidence) — case-sensitivity not specified) | Medium | Not Executed |
| TC_LOGIN_016 | Login | Verify presence of all login page elements | UI | User is on the login page | 1. Inspect the login page for email field, password field, Sign In button, Remember Me, Sign in with Google, SSO Sign In, and Sign in with Passkey | Not applicable | All listed elements are present and visible | High | Not Executed |
| TC_LOGIN_017 | Login | Verify labels and placeholders of the login fields | UI | User is on the login page | 1. Inspect the email field label/placeholder<br>2. Inspect the password field label/placeholder | Not applicable | Labels and placeholders are displayed as defined for the application (Inference (low confidence) — exact copy not provided) | Medium | Not Executed |
| TC_LOGIN_018 | Login | Verify password input is masked | UI | User is on the login page | 1. Enter a password in the password field<br>2. Observe the displayed characters | `ValidPass@123` | Password characters are masked | High | Not Executed |
| TC_LOGIN_019 | Login | Verify keyboard tab order on the login form | Usability | User is on the login page | 1. Place focus before the email field<br>2. Press Tab repeatedly through the form | Not applicable | Focus moves through the fields and Sign In button in a logical order | Medium | Not Executed |
| TC_LOGIN_020 | Login | Verify the Enter key submits the login form | Usability | User is on the login page with credentials entered | 1. Enter valid email and password<br>2. Press Enter in the password field | `valid.user@example.com` / `ValidPass@123` | Form submit occurs as if Sign In was clicked (Inference (low confidence) — keyboard submit not explicitly stated) | Medium | Not Executed |
| TC_LOGIN_021 | Login | Verify SQL injection string in the email field | Security | User is on the login page | 1. Enter a SQL injection string in the email field<br>2. Enter any password<br>3. Click Sign In | `' OR '1'='1` / `AnyPass@123` | Login is rejected with an error message and no database error or bypass occurs | High | Not Executed |
| TC_LOGIN_022 | Login | Verify script injection in the email field | Security | User is on the login page | 1. Enter a script payload in the email field<br>2. Click Sign In | `<script>alert('xss')</script>` / `AnyPass@123` | Payload is rejected or safely rendered; no script execution occurs | High | Not Executed |
| TC_LOGIN_023 | Login | Verify the login page is served over HTTPS | Security | Browser is available | 1. Navigate to `https://app.vwo.com/#/login`<br>2. Inspect the connection and URL scheme | Not applicable | Page loads over HTTPS with a valid certificate | High | Not Executed |
| TC_LOGIN_024 | Login | Verify login page behavior across supported browsers | Compatibility | Supported browsers are installed | 1. Open the login URL in each supported browser<br>2. Perform a valid login | `valid.user@example.com` / `ValidPass@123` | Login page renders and functions consistently across browsers | Medium | Not Executed |
| TC_LOGIN_025 | Login | Verify login page layout on a mobile viewport | Compatibility | Mobile viewport is available | 1. Open the login URL at a mobile viewport width<br>2. Inspect layout and controls | Viewport 375×667 | Elements remain visible and usable without overlap or truncation | Medium | Not Executed |
| TC_LOGIN_026 | Login | Verify error message clarity and field association | Usability | User is on the login page | 1. Trigger a validation error<br>2. Inspect the error message and its placement | `invalid-email-format` / `(blank)` | Error message is displayed near the relevant field and is readable | Medium | Not Executed |

---

# Requirement Traceability Matrix

| Requirement | Test Cases |
|---|---|
| R1 | TC_LOGIN_001, TC_LOGIN_002, TC_LOGIN_003, TC_LOGIN_012, TC_LOGIN_013 |
| R2 | TC_LOGIN_002, TC_LOGIN_003 |
| R3 | TC_LOGIN_004 |
| R4 | TC_LOGIN_005 |
| R5 | TC_LOGIN_006 |
| R6 | TC_LOGIN_008, TC_LOGIN_009, TC_LOGIN_010, TC_LOGIN_011, TC_LOGIN_012, TC_LOGIN_013, TC_LOGIN_026 |
| R7 | TC_LOGIN_007 |
| R8 | TC_LOGIN_016, TC_LOGIN_023, TC_LOGIN_024, TC_LOGIN_025 |
| F1 (context) | TC_LOGIN_023, TC_LOGIN_024, TC_LOGIN_025 |
| Security on login inputs | TC_LOGIN_021, TC_LOGIN_022 |
| Keyboard / form behavior | TC_LOGIN_019, TC_LOGIN_020 |

---

# Self-Validation Check

- Every test case maps to at least one verified fact (F1–F9) or an explicitly stated context detail.
- No feature, error message, or UI element has been invented; exact copy is recorded under Missing / Unknown Information.
- Inferred behaviors are labeled "Inference (low confidence)" in TC_LOGIN_002, TC_LOGIN_003, TC_LOGIN_014, TC_LOGIN_015, TC_LOGIN_017, and TC_LOGIN_020.
- Items requiring confirmation before execution: exact validation messages, Remember Me persistence rule, email trimming rule, password case-sensitivity, keyboard submit behavior, supported browser/viewport matrix, and SSO/Passkey preconditions.
- Output is deterministic and repeatable; test data is expressed as placeholders only.
