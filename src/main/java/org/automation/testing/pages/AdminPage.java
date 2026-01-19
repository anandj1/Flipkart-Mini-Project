package org.automation.testing.pages;

import org.automation.testing.utility.Utility;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

import java.io.IOException;

public class AdminPage {
    WebDriver driver;
    public AdminPage(WebDriver driver){
        this.driver=driver;
    }

    public void adminButton() throws IOException {
        driver.findElement(By.xpath(Utility.fetchLocatorsValue("admin_button"))).click();
    }

    public void systemUserUsername() throws IOException {
        WebElement systemUserUsernameEle=driver.findElement(By.xpath(Utility.fetchLocatorsValue("system_user_username")));
        systemUserUsernameEle.sendKeys((String) Utility.fetchPropertyValue("systemUsername"));
    }

    public void searchButton() throws IOException {
        driver.findElement(By.xpath(Utility.fetchLocatorsValue("search_button"))).click();
    }
}
