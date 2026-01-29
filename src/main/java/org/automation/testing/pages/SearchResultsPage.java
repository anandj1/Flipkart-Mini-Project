package org.automation.testing.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import java.time.Duration;

/**
 * Page Object Model for Search Results Page
 */
public class SearchResultsPage {
    private WebDriver driver;
    private static final Duration WAIT = Duration.ofSeconds(3);

    public SearchResultsPage(WebDriver driver) {
        this.driver = driver;
    }

    public void clickFirstProduct() {
        new WebDriverWait(driver, WAIT)
                .until(ExpectedConditions.elementToBeClickable(By.xpath("(.//*[@class=\"RG5Slk\"])[1]"))).click();
    }
}
