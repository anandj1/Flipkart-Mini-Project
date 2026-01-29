package org.automation.testing.baseclass;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import java.time.Duration;

/**
 * Base Test Class - Contains setup and teardown methods
 */
public class BaseTest {
    protected WebDriver driver;

    /**
     * Setup method - Initialize WebDriver
     */
    public void setUp() {
        ChromeOptions options = new ChromeOptions();
        // Disable popup notifications and improve stability
        options.addArguments("--disable-blink-features=AutomationControlled");
        options.setExperimentalOption("excludeSwitches", new String[] { "enable-automation" });
        options.setExperimentalOption("useAutomationExtension", false);

        driver = new ChromeDriver(options);

        driver.manage().window().maximize();
        // Add implicit wait to handle any timing issues
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
        // Set page load timeout
        driver.manage().timeouts().pageLoadTimeout(Duration.ofSeconds(20));
    }

    /**
     * Teardown method - Close browser
     */
    public void tearDown() {
        if (driver != null) {
            driver.quit();
        }
    }

    /**
     * Get WebDriver instance
     * 
     * @return WebDriver
     */
    public WebDriver getDriver() {
        return driver;
    }
}
