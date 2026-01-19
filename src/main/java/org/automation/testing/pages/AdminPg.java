package org.automation.testing.pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class AdminPg {
    public  WebDriver driver;
    public AdminPg(WebDriver driver){
        this.driver = driver;
        PageFactory.initElements(driver,this);
    }

    @FindBy(xpath = "//span[text()='Admin']")
    public WebElement adminBtn;

    @FindBy(xpath = "(//div[@class='oxd-grid-item oxd-grid-item--gutters']//input)[1]")
    public WebElement systemUsername;

    @FindBy(xpath = "//button[@type='submit']")
    public WebElement searchBtn;

    @FindBy(xpath = "(//div[text()='Admin'])[1]")
    WebElement recordFound;

}
