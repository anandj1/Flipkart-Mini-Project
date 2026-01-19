package org.automation.testing.baseclass;

import org.automation.testing.utility.Utility;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;

import java.io.IOException;
import java.time.Duration;

public class BaseClass {
    public WebDriver driver;
    @BeforeMethod
    public void setUp() throws Exception {
        if(Utility.fetchPropertyValue("browser").equals("chrome")) {
            driver = new ChromeDriver();
        }
        else if(Utility.fetchPropertyValue("browser").equals("firefox")){
            driver = new FirefoxDriver();
        }
        else if(Utility.fetchPropertyValue("browser").equals("edge")){
            driver = new EdgeDriver();
        }
    driver.get(Utility.fetchPropertyValue("URL").toString());
    driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
    }

    @AfterMethod
    public void tearDown(){
    driver.quit();
    }
}
