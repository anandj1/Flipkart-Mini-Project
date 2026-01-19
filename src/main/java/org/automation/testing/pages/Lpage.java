package org.automation.testing.pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class Lpage {
    public WebDriver driver;

    public Lpage(WebDriver driver){
        this.driver = driver;
        PageFactory.initElements(driver, this); // <-- here
    }

    @FindBy(name = "username")
    public WebElement username;

    @FindBy(name="password")
    public WebElement password;

    @FindBy(xpath = "//button[@type='submit']")
    public WebElement loginBtn;

}
