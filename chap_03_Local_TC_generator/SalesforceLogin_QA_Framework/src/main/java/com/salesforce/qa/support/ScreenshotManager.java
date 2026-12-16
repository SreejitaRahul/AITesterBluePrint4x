package com.salesforce.qa.support;

import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;

import java.io.File;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.StandardCopyOption;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public final class ScreenshotManager {

    private static final Path SCREENSHOT_DIRECTORY = Paths.get("test-output", "screenshots");
    private static final DateTimeFormatter TIMESTAMP_FORMAT = DateTimeFormatter.ofPattern("yyyyMMdd_HHmmss_SSS");

    private ScreenshotManager() {
    }

    public static void capture(WebDriver driver, String testName) {
        try {
            if (!(driver instanceof TakesScreenshot screenshotDriver)) {
                return;
            }
            Files.createDirectories(SCREENSHOT_DIRECTORY);
            File sourceFile = screenshotDriver.getScreenshotAs(OutputType.FILE);
            String safeName = testName.replaceAll("[^a-zA-Z0-9._-]", "_");
            Path destination = SCREENSHOT_DIRECTORY.resolve(
                    safeName + "_" + LocalDateTime.now().format(TIMESTAMP_FORMAT) + ".png");
            Files.copy(sourceFile.toPath(), destination, StandardCopyOption.REPLACE_EXISTING);
        } catch (Exception ignored) {
        }
    }
}
