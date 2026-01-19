package org.automation.testing.pages;

import org.automation.testing.utility.Utility;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

import java.io.IOException;

public class LoginPage {
    WebDriver driver;
    public LoginPage(WebDriver driver){
        this.driver=driver;
    }
    public void enterUserName(String uname) throws IOException {
        driver.findElement(By.name(Utility.fetchLocatorsValue("login_username_name"))).sendKeys(uname);
    }

    public void enterPassword(String password) throws IOException {
        driver.findElement(By.name(Utility.fetchLocatorsValue("login_password_name"))).sendKeys(password);
    }

    public void clickLoginButton() throws IOException {
        driver.findElement(By.xpath(Utility.fetchLocatorsValue("login_button_xpath"))).click();
    }
}
