package com.salesforce.qa.base;

import com.salesforce.qa.config.ConfigurationManager;
import com.salesforce.qa.driver.DriverFactory;
import com.salesforce.qa.driver.DriverSession;
import com.salesforce.qa.exceptions.FrameworkException;
import com.salesforce.qa.pages.LoginPage;
import com.salesforce.qa.support.ScreenshotManager;
import org.openqa.selenium.WebDriver;
import org.testng.ITestResult;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeTest;

public abstract class BaseTest {

    protected WebDriver driver;
    protected LoginPage loginPage;

    @BeforeTest(alwaysRun = true)
    public void validateEnvironment() {
        try {
            ConfigurationManager.validate();
        } catch (FrameworkException exception) {
            throw new FrameworkException("Environment validation failed: " + exception.getMessage(), exception);
        }
    }

    @BeforeMethod(alwaysRun = true)
    public void setUp() {
        try {
            driver = DriverFactory.create();
            DriverSession.start(driver);
            driver.get(ConfigurationManager.getUrl());
            loginPage = new LoginPage(driver);
        } catch (Exception exception) {
            if (DriverSession.hasActiveSession()) {
                DriverSession.end();
            }
            throw new FrameworkException("Test setup failed: " + exception.getMessage(), exception);
        }
    }

    @AfterMethod(alwaysRun = true)
    public void tearDown(ITestResult result) {
        try {
            if (result.getStatus() == ITestResult.FAILURE && DriverSession.hasActiveSession()) {
                ScreenshotManager.capture(DriverSession.get(), result.getMethod().getMethodName());
            }
        } catch (Exception ignored) {
        }
        if (DriverSession.hasActiveSession()) {
            DriverSession.end();
        }
    }

    @AfterTest(alwaysRun = true)
    public void cleanUpEnvironment() {
        if (DriverSession.hasActiveSession()) {
            DriverSession.end();
        }
    }
}
