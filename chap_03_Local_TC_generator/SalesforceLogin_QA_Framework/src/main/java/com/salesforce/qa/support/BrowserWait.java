package com.salesforce.qa.support;

import com.salesforce.qa.config.ConfigurationManager;
import com.salesforce.qa.exceptions.FrameworkException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public final class BrowserWait {

    private BrowserWait() {
    }

    private static WebDriverWait waitFor(WebDriver driver) {
        return new WebDriverWait(driver, Duration.ofSeconds(ConfigurationManager.getExplicitTimeout()));
    }

    public static WebElement visible(WebDriver driver, WebElement element) {
        try {
            return waitFor(driver).until(ExpectedConditions.visibilityOf(element));
        } catch (Exception exception) {
            throw new FrameworkException("Element did not become visible within timeout", exception);
        }
    }

    public static WebElement clickable(WebDriver driver, WebElement element) {
        try {
            return waitFor(driver).until(ExpectedConditions.elementToBeClickable(element));
        } catch (Exception exception) {
            throw new FrameworkException("Element did not become clickable within timeout", exception);
        }
    }

    public static boolean invisible(WebDriver driver, WebElement element) {
        try {
            return waitFor(driver).until(ExpectedConditions.invisibilityOf(element));
        } catch (Exception exception) {
            throw new FrameworkException("Element did not become invisible within timeout", exception);
        }
    }

    public static void waitForUrlToContain(WebDriver driver, String fraction) {
        try {
            waitFor(driver).until(ExpectedConditions.urlContains(fraction));
        } catch (Exception exception) {
            throw new FrameworkException("URL did not contain '" + fraction + "' within timeout", exception);
        }
    }

    public static void waitForUrlToChange(WebDriver driver, String originalUrl) {
        try {
            waitFor(driver).until(webDriver -> !webDriver.getCurrentUrl().equals(originalUrl));
        } catch (Exception exception) {
            throw new FrameworkException("URL did not change from '" + originalUrl + "' within timeout", exception);
        }
    }
}
