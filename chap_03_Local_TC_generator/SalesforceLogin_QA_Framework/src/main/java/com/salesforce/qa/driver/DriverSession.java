package com.salesforce.qa.driver;

import com.salesforce.qa.exceptions.FrameworkException;
import org.openqa.selenium.WebDriver;

public final class DriverSession {

    private static final ThreadLocal<WebDriver> SESSION = new ThreadLocal<>();

    private DriverSession() {
    }

    public static void start(WebDriver driver) {
        SESSION.set(driver);
    }

    public static WebDriver get() {
        WebDriver driver = SESSION.get();
        if (driver == null) {
            throw new FrameworkException("No active WebDriver session for the current thread");
        }
        return driver;
    }

    public static boolean hasActiveSession() {
        return SESSION.get() != null;
    }

    public static void end() {
        WebDriver driver = SESSION.get();
        try {
            if (driver != null) {
                driver.quit();
            }
        } catch (Exception ignored) {
        } finally {
            SESSION.remove();
        }
    }
}
