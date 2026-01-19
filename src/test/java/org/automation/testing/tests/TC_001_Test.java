package org.automation.testing.tests;

import org.automation.testing.baseclass.BaseClass;
import org.automation.testing.exceldata.ExcelDataGenerator;
import org.automation.testing.pages.LoginPage;
import org.automation.testing.pages.Lpage;
import org.automation.testing.utility.Utility;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.testng.Assert;
import org.testng.annotations.Test;

import java.io.IOException;

public class TC_001_Test extends BaseClass {

    @Test(dataProvider = "Excel", dataProviderClass = ExcelDataGenerator.class)
    public void test1(String username,String password)throws IOException {
        Lpage login = new Lpage(driver);
        login.username.sendKeys(username);
        login.password.sendKeys(password);
        login.loginBtn.click();

        //Assertion
        String expectedWindow="Dashboard";
        String actualWindow = driver.findElement(By.xpath("//h6[text()='Dashboard']")).getText();
        System.out.println("Expected window::"+expectedWindow+" and Actual window::"+actualWindow);
        Assert.assertEquals(actualWindow,expectedWindow,"Login failed");

    }

}
