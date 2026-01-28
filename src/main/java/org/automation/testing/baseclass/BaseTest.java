package org.automation.testing.baseclass;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

/**
 * Base Test Class - Contains setup and teardown methods
 */
public class BaseTest {
    protected WebDriver driver;

    /**
     * Setup method - Initialize WebDriver
     */
    public void setUp() {
        driver = new ChromeDriver();
        
        driver.manage().window().maximize();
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
     * @return WebDriver
     */
    public WebDriver getDriver() {
        return driver;
    }
}
