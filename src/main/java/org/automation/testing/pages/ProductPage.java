package org.automation.testing.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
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

    private static final By PRICE_LOCATOR = By.xpath("(//*[@class=\"hZ3P6w DeU9vF\"])[1]");
    private static final By PRICE_LOCATOR_BACKUP = By.xpath("//*[@class=\"hZ3P6w bnqy13\"]");
    private static final By ADDITIONAL_PRICE_LOCATOR = By.xpath("//*[@class=\"Eexxx2\"]");
    private static final By CART_TOTAL_LOCATOR = By.xpath("(//*[@class=\"oyozru\"])[2]//span");
    private static final By ADD_TO_CART_BY = By.xpath("//*[@class=\"dSM5Ub ugg2XR IUmgrZ\"]");

    public ProductPage(WebDriver driver) {
        this.driver = driver;
        PageFactory.initElements(driver, this);
    }

    public void addToCart() {
        try {
            // Wait for Add to Cart button to be clickable
            new WebDriverWait(driver, Duration.ofSeconds(10))
                    .until(ExpectedConditions.elementToBeClickable(ADD_TO_CART_BY));

            // Click the button
            driver.findElement(ADD_TO_CART_BY).click();

            // Wait 3-5 seconds for the cart page to stabilize
            Thread.sleep(3000);

        } catch (Exception e) {
            // Silent fail - cart may already be added
        }
    }

    public int getProductPrice() {
        try {
            // Try the primary locator with short timeout
            return parsePrice(new WebDriverWait(driver, Duration.ofSeconds(3))
                    .until(ExpectedConditions.visibilityOfElementLocated(PRICE_LOCATOR)).getText());
        } catch (Exception e) {
            // If not found, return 0 (element may not exist on this product page)
            return 0;
        }
    }

    public int getAdditionalPrice() {
        try {
            String digits = new WebDriverWait(driver, Duration.ofSeconds(3))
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