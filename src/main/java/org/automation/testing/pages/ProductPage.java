package org.automation.testing.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import java.time.Duration;
import java.util.Arrays;

/**
 * Page Object Model for Product Details Page
 */
public class ProductPage {
    private WebDriver driver;
    private static final int WAIT_SECONDS = 12;

    @FindBy(xpath = "//*[@class=\"dSM5Ub ugg2XR IUmgrZ\"]")
    private org.openqa.selenium.WebElement addToCartButton;

    private static final By PRICE_LOCATOR = By.xpath("(//*[@class=\"oyozru\"]//span)[2]");
    private static final By PRICE_LOCATOR2 = By.xpath("//*[@class=\"hZ3P6w bnqy13\"]");
    private static final By ADDITIONAL_PRICE_LOCATOR = By.xpath("//*[@class=\"Eexxx2\"]");
    private static final By CART_TOTAL_LOCATOR = By.xpath("(//*[@class=\"oyozru\"])[2]//span");
    private static final By ADD_TO_CART_BY = By.xpath("//*[@class=\"dSM5Ub ugg2XR IUmgrZ\"]");

    public ProductPage(WebDriver driver) {
        this.driver = driver;
        PageFactory.initElements(driver, this);
    }

    public void addToCart() {
        try {
            // Keep original short settle; reduce to 500ms to be responsive.
            Thread.sleep(900);

            new WebDriverWait(driver, Duration.ofSeconds(WAIT_SECONDS))
                    .until(ExpectedConditions.elementToBeClickable(ADD_TO_CART_BY));
            driver.findElement(ADD_TO_CART_BY).click();

            // Wait for cart UI to be ready (deterministic readiness instead of blind wait)
            new WebDriverWait(driver, Duration.ofSeconds(20))
                    .until(ExpectedConditions.visibilityOfElementLocated(CART_TOTAL_LOCATOR));

            // Wait at least 5 seconds for the add to cart page to fully load
            Thread.sleep(3000);

        } catch (Exception e) {
            // Silent fail - cart may already be added
        }
    }

    public int getProductPrice() {
        for (By locator : Arrays.asList(PRICE_LOCATOR2, PRICE_LOCATOR)) {
            try {
                return parsePrice(new WebDriverWait(driver, Duration.ofSeconds(WAIT_SECONDS))
                        .until(ExpectedConditions.visibilityOfElementLocated(locator)).getText());
            } catch (Exception e) {
                // try next locator
            }
        }
        return 0;
    }

    public int getAdditionalPrice() {
        try {
            String digits = new WebDriverWait(driver, Duration.ofSeconds(8))
                    .until(ExpectedConditions.visibilityOfElementLocated(ADDITIONAL_PRICE_LOCATOR))
                    .getText().replaceAll("[^0-9]", "");
            return digits.isEmpty() ? 0 : Integer.parseInt(digits);
        } catch (Exception e) {
            return 0;
        }
    }

    public int getCartFinalPrice() {
        try {
            return parsePrice(new WebDriverWait(driver, Duration.ofSeconds(WAIT_SECONDS))
                    .until(ExpectedConditions.visibilityOfElementLocated(CART_TOTAL_LOCATOR))
                    .getText());
        } catch (Exception e) {
            return 0;
        }
    }

    private int parsePrice(String priceString) {
        try {
            String digits = priceString.replaceAll("[^0-9]", "");
            return digits.isEmpty() ? 0 : Integer.parseInt(digits);
        } catch (Exception e) {
            return 0;
        }
    }
}