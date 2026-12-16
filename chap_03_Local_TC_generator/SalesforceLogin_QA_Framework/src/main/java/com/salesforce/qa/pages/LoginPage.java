package com.salesforce.qa.pages;

import com.salesforce.qa.exceptions.FrameworkException;
import com.salesforce.qa.support.BrowserWait;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class LoginPage {

    private final WebDriver driver;

    @FindBy(xpath = "//input[@id='username']")
    private WebElement usernameInput;

    @FindBy(xpath = "//input[@id='password']")
    private WebElement passwordInput;

    @FindBy(xpath = "//input[@id='Login']")
    private WebElement loginButton;

    @FindBy(xpath = "//input[@id='rememberUn']")
    private WebElement rememberMeCheckbox;

    @FindBy(xpath = "//div[@id='error']")
    private WebElement errorMessage;

    @FindBy(xpath = "//a[contains(@href,'forgot')]")
    private WebElement forgotPasswordLink;

    public LoginPage(WebDriver driver) {
        this.driver = driver;
        PageFactory.initElements(driver, this);
    }

    public void enterUsername(String username) {
        try {
            WebElement field = BrowserWait.visible(driver, usernameInput);
            field.clear();
            field.sendKeys(username == null ? "" : username);
        } catch (Exception exception) {
            throw new FrameworkException("Failed to enter username", exception);
        }
    }

    public void enterPassword(String password) {
        try {
            WebElement field = BrowserWait.visible(driver, passwordInput);
            field.clear();
            field.sendKeys(password == null ? "" : password);
        } catch (Exception exception) {
            throw new FrameworkException("Failed to enter password", exception);
        }
    }

    public void toggleRememberMe() {
        try {
            WebElement checkbox = BrowserWait.clickable(driver, rememberMeCheckbox);
            if (!checkbox.isSelected()) {
                checkbox.click();
            }
        } catch (Exception exception) {
            throw new FrameworkException("Failed to toggle remember me checkbox", exception);
        }
    }

    public void submit() {
        try {
            BrowserWait.clickable(driver, loginButton).click();
        } catch (Exception exception) {
            throw new FrameworkException("Failed to click login button", exception);
        }
    }

    public void login(String username, String password) {
        enterUsername(username);
        enterPassword(password);
        submit();
    }

    public void loginWithRememberMe(String username, String password) {
        enterUsername(username);
        enterPassword(password);
        if (!isRememberMeSelected()) {
            toggleRememberMe();
        }
        submit();
    }

    public boolean waitForLoginPageClosed() {
        try {
            return BrowserWait.invisible(driver, usernameInput);
        } catch (Exception exception) {
            return false;
        }
    }

    public boolean isLoginFormDisplayed() {
        try {
            return BrowserWait.visible(driver, usernameInput).isDisplayed()
                    && passwordInput.isDisplayed()
                    && loginButton.isDisplayed();
        } catch (Exception exception) {
            return false;
        }
    }

    public boolean isErrorMessageDisplayed() {
        try {
            return BrowserWait.visible(driver, errorMessage).isDisplayed();
        } catch (Exception exception) {
            return false;
        }
    }

    public String getErrorMessage() {
        try {
            return BrowserWait.visible(driver, errorMessage).getText().trim();
        } catch (Exception exception) {
            return "";
        }
    }

    public boolean isRememberMeDisplayed() {
        try {
            return BrowserWait.visible(driver, rememberMeCheckbox).isDisplayed();
        } catch (Exception exception) {
            return false;
        }
    }

    public boolean isRememberMeSelected() {
        try {
            BrowserWait.visible(driver, rememberMeCheckbox);
            return rememberMeCheckbox.isSelected();
        } catch (Exception exception) {
            return false;
        }
    }

    public boolean isForgotPasswordLinkDisplayed() {
        try {
            return BrowserWait.visible(driver, forgotPasswordLink).isDisplayed();
        } catch (Exception exception) {
            return false;
        }
    }
}
