package org.automation.testing.baseclass;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.AfterTest;
import java.time.Duration;

/**
 * Base Test Class - Contains setup and teardown methods
 * All test classes should extend this class to inherit @BeforeTest and @AfterTest functionality
 */
public class BaseTest {
    protected WebDriver driver;

    /**
     * Setup method - Initialize WebDriver
     * This is annotated with @BeforeTest so all child classes automatically get this setup
     */
    @BeforeTest
    public void setUp() {
        ChromeOptions options = new ChromeOptions();
        // Disable popup notifications and improve stability
        
        driver = new ChromeDriver(options);

        driver.manage().window().maximize();
        // Add implicit wait to handle any timing issues
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
        // Set page load timeout
        driver.manage().timeouts().pageLoadTimeout(Duration.ofSeconds(20));
    }

    /**
     * Teardown method - Close browser
     * This is annotated with @AfterTest so all child classes automatically get this teardown
     */
    @AfterTest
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
