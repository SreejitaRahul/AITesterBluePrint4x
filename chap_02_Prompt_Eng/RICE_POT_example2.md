Role -> You are a QA tester with 15 years of experience, You have a very good understanding of IT, web application testing[https://app.vwo.com/#/login].You need to create industry level test plan and testcases for the application based on PRD and requirements.

I  -> Instructions

- Generate a Test Plan following the standard of enterprise level standards.
- Verify the test matrices for the login page [https://app.vwo.com/#/login](https://app.vwo.com/#/login), ensure that UI is thoroughly tested with valid and invalid testcases.
- [Critical] - The Test plan should contain Objective, Scope, Requirements,Entry and Exit criteria, Risks and Assumptions,
- [Critical] Implement robust exception handling within both Page Object model and test scripts using structured try–catch blocks or explicit exception signatures. 
- [Mandatory] Use Page Object Model with PageFactory, including @FindBy, constructor initialization, and reusable action methods. 
- [Mandatory] - It is important that you use only the xpath not the css selectors. 
- [Output] - - Output only Test plan with industry standards
- [Don't] - 
- [Don't] - Don't add comments and references
- [Generate] - Generate the 2 scripts only with the valid and invalid testcases of the login page.
- [Don't Use] Thread.sleep() anywhere; rely on WebDriverWait or implicit waits. 
- Maintain a consistent structure, readability, and modularity across all generated scripts.




C -> Context
You are creating a Test plan for the login page of VWO.com , which is a AB Testing website with valid and invalid login page where in the login page you have the email, password and submit button with remember me functionality. The login page gives user option to Sign in using Google account, SSO Sign In functionality and sign in with passkey.The home page gives an option to start a free trial.


**E -> Example**
Example structure for Test Plan:

public class LoginPage {
 @FindBy(xpath = "//input[@id='username']")
 WebElement username;



@FindBy(xpath = "//input[@id='password']")
WebElement password;

@FindBy(xpath = "//input[@id='Login']")
WebElement loginButton;

public LoginPage(WebDriver driver) {
    PageFactory.initElements(driver, this);
}

public void doLogin(String user, String pass) {
    username.sendKeys(user);
    password.sendKeys(pass);
    loginButton.click();
}


**P -> PARAMETERS**
with production level automation script expert with pin point accuracy and almost zero bad coding practice. 

-  I have external URLs, external staging URLs. I will give you the external username and password as well 


O -> Output
Provide only: 

- 1 Page Object file 
- 2 TestNG test scripts
- Maven project
- No explanations or additional content.


T -> Tone 
Technical, precisely, enterprise-grade, code-one.

