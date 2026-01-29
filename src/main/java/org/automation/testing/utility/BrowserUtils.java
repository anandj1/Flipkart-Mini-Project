package org.automation.testing.utility;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.By;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import java.time.Duration;

/**
 * Utility class for browser operations
 */
public class BrowserUtils {
    private static final Duration WAIT = Duration.ofSeconds(5);

    public static void waitForElementVisible(WebDriver driver, By locator) {
        new WebDriverWait(driver, WAIT).until(ExpectedConditions.visibilityOfElementLocated(locator));
    }

    public static void switchToWindowByTitle(WebDriver driver, String titleContains) {
        for (String window : driver.getWindowHandles()) {
            driver.switchTo().window(window);
            if (driver.getTitle().contains(titleContains))
                return;
        }
    }

    
}
