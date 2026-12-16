package com.salesforce.qa.tests;

import com.salesforce.qa.base.BaseTest;
import com.salesforce.qa.config.ConfigurationManager;
import com.salesforce.qa.support.BrowserWait;
import org.testng.Assert;
import org.testng.SkipException;
import org.testng.annotations.Test;

public class ValidLoginTests extends BaseTest {

    @Test(groups = {"login", "valid"})
    public void verifyLoginPageElementsDisplayed() {
        Assert.assertTrue(loginPage.isLoginFormDisplayed(),
                "Username, password and login button should be displayed");
        Assert.assertTrue(loginPage.isRememberMeDisplayed(),
                "Remember me checkbox should be displayed");
        Assert.assertTrue(loginPage.isForgotPasswordLinkDisplayed(),
                "Forgot password link should be displayed");
    }

    @Test(groups = {"login", "valid"})
    public void verifyLoginWithValidCredentials() {
        requireValidCredentials();
        try {
            String initialUrl = driver.getCurrentUrl();
            loginPage.login(ConfigurationManager.getValidUsername(), ConfigurationManager.getValidPassword());
            Assert.assertTrue(loginPage.waitForLoginPageClosed(),
                    "Login form should close after successful login");
            BrowserWait.waitForUrlToChange(driver, initialUrl);
        } catch (Exception exception) {
            Assert.fail("Valid login failed: " + exception.getMessage(), exception);
        }
    }

    @Test(groups = {"login", "valid"})
    public void verifyLoginWithRememberMeEnabled() {
        requireValidCredentials();
        try {
            Assert.assertFalse(loginPage.isRememberMeSelected(),
                    "Remember me checkbox should be unchecked by default");
            String initialUrl = driver.getCurrentUrl();
            loginPage.enterUsername(ConfigurationManager.getValidUsername());
            loginPage.enterPassword(ConfigurationManager.getValidPassword());
            loginPage.toggleRememberMe();
            Assert.assertTrue(loginPage.isRememberMeSelected(),
                    "Remember me checkbox should be selected after clicking");
            loginPage.submit();
            Assert.assertTrue(loginPage.waitForLoginPageClosed(),
                    "Login form should close after successful login with remember me");
            BrowserWait.waitForUrlToChange(driver, initialUrl);
        } catch (Exception exception) {
            Assert.fail("Remember me login failed: " + exception.getMessage(), exception);
        }
    }

    private void requireValidCredentials() {
        if (!ConfigurationManager.hasValidCredentials()) {
            throw new SkipException("Valid credentials are not configured; pass -Dvalid.username and -Dvalid.password");
        }
    }
}
