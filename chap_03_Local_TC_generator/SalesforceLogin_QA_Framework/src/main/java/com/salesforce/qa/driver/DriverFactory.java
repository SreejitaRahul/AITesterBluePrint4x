package com.salesforce.qa.driver;

import com.salesforce.qa.config.ConfigurationManager;
import com.salesforce.qa.exceptions.FrameworkException;
import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.edge.EdgeOptions;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.firefox.FirefoxOptions;

import java.time.Duration;
import java.util.Locale;

public final class DriverFactory {

    private DriverFactory() {
    }

    public static WebDriver create() {
        try {
            String browser = ConfigurationManager.getBrowser().toLowerCase(Locale.ROOT);
            boolean headless = ConfigurationManager.isHeadless();
            WebDriver driver = switch (browser) {
                case "chrome" -> createChrome(headless);
                case "firefox" -> createFirefox(headless);
                case "edge" -> createEdge(headless);
                default -> throw new FrameworkException("Unsupported browser: " + browser);
            };
            driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(ConfigurationManager.getImplicitTimeout()));
            driver.manage().timeouts().pageLoadTimeout(Duration.ofSeconds(ConfigurationManager.getPageLoadTimeout()));
            return driver;
        } catch (FrameworkException exception) {
            throw exception;
        } catch (Exception exception) {
            throw new FrameworkException("Failed to create WebDriver instance", exception);
        }
    }

    private static WebDriver createChrome(boolean headless) {
        WebDriverManager.chromedriver().setup();
        ChromeOptions options = new ChromeOptions();
        options.addArguments("--start-maximized");
        options.addArguments("--disable-notifications");
        options.addArguments("--remote-allow-origins=*");
        options.addArguments("--disable-gpu");
        if (headless) {
            options.addArguments("--headless=new");
            options.addArguments("--window-size=1920,1080");
        }
        return new ChromeDriver(options);
    }

    private static WebDriver createFirefox(boolean headless) {
        WebDriverManager.firefoxdriver().setup();
        FirefoxOptions options = new FirefoxOptions();
        options.addArguments("--disable-notifications");
        if (headless) {
            options.addArguments("-headless");
        }
        return new FirefoxDriver(options);
    }

    private static WebDriver createEdge(boolean headless) {
        WebDriverManager.edgedriver().setup();
        EdgeOptions options = new EdgeOptions();
        options.addArguments("--start-maximized");
        options.addArguments("--disable-notifications");
        options.addArguments("--remote-allow-origins=*");
        if (headless) {
            options.addArguments("--headless=new");
            options.addArguments("--window-size=1920,1080");
        }
        return new EdgeDriver(options);
    }
}
