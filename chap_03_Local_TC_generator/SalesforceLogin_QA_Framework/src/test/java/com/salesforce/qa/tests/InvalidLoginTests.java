package com.salesforce.qa.tests;

import com.salesforce.qa.base.BaseTest;
import com.salesforce.qa.config.ConfigurationManager;
import org.testng.Assert;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import java.util.Locale;

public class InvalidLoginTests extends BaseTest {

    @DataProvider(name = "invalidCredentialCases")
    public Object[][] invalidCredentialCases() {
        return new Object[][]{
                {ConfigurationManager.getInvalidUsername(), ConfigurationManager.getInvalidPassword(), "check your username and password"},
                {"", ConfigurationManager.getInvalidPassword(), "username"},
                {ConfigurationManager.getInvalidUsername(), "", "password"},
                {"not-an-email-format", ConfigurationManager.getInvalidPassword(), ""}
        };
    }

    @Test(dataProvider = "invalidCredentialCases", groups = {"login", "invalid"})
    public void verifyLoginRejectedWithInvalidCredentials(String username, String password, String expectedFragment) {
        try {
            loginPage.login(username, password);
            Assert.assertTrue(loginPage.isErrorMessageDisplayed(),
                    "Error message should be displayed for rejected credentials");
            String errorText = loginPage.getErrorMessage();
            Assert.assertFalse(errorText.isEmpty(), "Error message text should not be empty");
            if (!expectedFragment.isEmpty()) {
                Assert.assertTrue(errorText.toLowerCase(Locale.ROOT).contains(expectedFragment.toLowerCase(Locale.ROOT)),
                        "Error message should contain '" + expectedFragment + "' but was: '" + errorText + "'");
            }
            Assert.assertTrue(loginPage.isLoginFormDisplayed(),
                    "Login form should remain displayed after invalid login");
        } catch (Exception exception) {
            Assert.fail("Invalid login case failed: " + exception.getMessage(), exception);
        }
    }

    @Test(groups = {"login", "invalid"})
    public void verifyRememberMeUncheckedByDefault() {
        Assert.assertFalse(loginPage.isRememberMeSelected(),
                "Remember me checkbox should be unchecked by default");
    }
}
