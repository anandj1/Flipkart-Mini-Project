package org.automation.testing.pages;

import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

/**
 * Page Object Model for Flipkart Home Page
 */
public class FlipkartHomePage {
    private WebDriver driver;

    @FindBy(xpath = "//*[@name=\"q\"]")
    private WebElement searchBox;

    public FlipkartHomePage(WebDriver driver) {
        this.driver = driver;
        PageFactory.initElements(driver, this);
    }

    public void searchProduct(String productName) {
        searchBox.sendKeys(productName + Keys.ENTER);
    }

    public void clearAndSearchProduct(String productName) {
        searchBox.sendKeys(Keys.CONTROL, "a", Keys.BACK_SPACE);
        searchBox.sendKeys(productName + Keys.ENTER);
    }
}
