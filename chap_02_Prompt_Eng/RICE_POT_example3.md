R -> Role
You are a Senior QA Engineer with 15 years of experience in IT and web application testing. You have a very good understanding of SaaS products and AB testing platforms like [https://app.vwo.com/#/login](https://app.vwo.com/#/login). You need to create an industry-level Test Plan and a complete set of manual Test Cases for the login page of this application.

I -> Instructions

- Generate a Test Plan following enterprise-level standards.
- Generate a complete set of manual Test Cases for the login page [https://app.vwo.com/#/login](https://app.vwo.com/#/login), ensuring the UI and functionality are thoroughly tested with valid and invalid scenarios.
- [Critical] - The Test Plan must contain Objective, Scope (In-Scope / Out-of-Scope), Requirements, Test Strategy, Test Environment, Entry Criteria, Exit Criteria, Risks, Assumptions, and Deliverables.
- [Critical] - Cover both positive and negative test cases: valid login, invalid email, invalid password, blank fields, and field-level validation.
- [Critical] - Include test cases for the alternate sign-in options: Sign in with Google, SSO Sign In, and Sign in with Passkey.
- [Critical] - Include test cases for the Remember Me functionality and the "Start a free trial" link on the home page.
- [Mandatory] - Assign each test case a unique ID, and include Module, Scenario, Preconditions, Test Steps, Test Data, Expected Result, Priority, and Status columns.
- [Mandatory] - Tag each test case with a Type (Functional, UI, Negative, Security, Compatibility, Usability).
- [Mandatory] - Follow standard test design techniques: Equivalence Partitioning, Boundary Value Analysis, and Error Guessing.
- [Output] - Output only the Test Plan and the Test Cases table, no explanations or extra text.
- [Don't] - Don't add comments, references, or theoretical explanations.
- [Don't] - Don't invent features that are not present on the login page described in the Context.
- Maintain a consistent structure, readability, and traceability between the Test Plan and the Test Cases.

C -> Context
You are creating a Test Plan and Test Cases for the login page of VWO.com, which is an AB Testing SaaS website. The login page has:
- An email field, a password field, and a Sign In button.
- Remember Me functionality.
- Sign in with Google option.
- SSO Sign In functionality.
- Sign in with Passkey functionality.
- Validation for empty fields, invalid email format, and wrong credentials with error messages.
The home page gives an option to start a free trial.

E -> Example
Example structure for a Test Case:

| TC_ID | Module | Scenario | Type | Preconditions | Test Steps | Test Data | Expected Result | Priority | Status |
|---|---|---|---|---|---|---|---|---|---|
| TC_LOGIN_001 | Login | Verify login with valid credentials | Functional | User is on the login page | 1. Enter valid email<br>2. Enter valid password<br>3. Click Sign In | valid@example.com / Valid@123 | User is logged in and redirected to the dashboard | High | Not Executed |
| TC_LOGIN_002 | Login | Verify login with invalid password | Negative | User is on the login page | 1. Enter valid email<br>2. Enter invalid password<br>3. Click Sign In | valid@example.com / Wrong@123 | Error message "Invalid credentials" is displayed and user stays on the login page | High | Not Executed |

P -> PARAMETERS
- Production-level QA documentation with pinpoint accuracy and almost zero ambiguity.
- The application URL is external: [https://app.vwo.com/#/login](https://app.vwo.com/#/login). Valid and invalid credentials will be provided via external test data.
- Test data must be shown as placeholders, not hardcoded real credentials.
- Cover minimum 20 test cases across Functional, UI, Negative, Security, Compatibility, and Usability types.
- Every test case must map back to a requirement or scope item defined in the Test Plan.

O -> Output
Provide only:
- 1 Test Plan document
- 1 Test Cases table with all columns defined above
- 1 Requirement Traceability Matrix mapping Test Case IDs to requirements
- No explanations or additional content.

T -> Tone
Technical, precise, enterprise-grade, documentation-focused.
