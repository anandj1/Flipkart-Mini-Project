package org.automation.testing.tests;

import org.automation.testing.baseclass.BaseClass;
import org.automation.testing.exceldata.ExcelDataGenerator;
import org.automation.testing.pages.LoginPage;
import org.openqa.selenium.By;
import org.testng.Assert;
import org.testng.annotations.Test;

public class TC_001_Validate_Login_Functionality extends BaseClass {
    @Test(dataProvider = "Excel", dataProviderClass = ExcelDataGenerator.class)
    public void tc_001_Login_Functionality(String username,String password) throws Exception {

        LoginPage login = new LoginPage(driver);
//        login.enterUserName((String) Utility.fetchPropertyValue("username")); //type cast Object to String
//        login.enterPassword((String) Utility.fetchPropertyValue("password"));
        login.enterUserName(username); //type cast Object to String
        login.enterPassword(password);
        login.clickLoginButton();
        String expectedWindow="Dashboard";
        String actualWindow = driver.findElement(By.xpath("//h6[text()='Dashboard']")).getText();
        System.out.println("Expected window::"+expectedWindow+" and Actual window::"+actualWindow);
        Assert.assertEquals(actualWindow,expectedWindow,"Login failed");
    }


}
