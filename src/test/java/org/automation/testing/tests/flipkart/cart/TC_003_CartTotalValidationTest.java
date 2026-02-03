package org.automation.testing.tests.flipkart.cart;

import org.automation.testing.baseclass.BaseTest;
import org.automation.testing.pages.FlipkartHomePage;
import org.automation.testing.pages.ProductPage;
import org.automation.testing.pages.SearchResultsPage;
import org.automation.testing.utility.BrowserUtils;
import org.automation.testing.utility.ConfigReader;
import org.openqa.selenium.By;
import org.testng.Assert;
import org.testng.annotations.Test;

/**
 * Test Case TC_004: Cart Total Validation
 * 
 * Description: Tests the complete cart flow with multiple products and
 * validates total price

 */
public class TC_003_CartTotalValidationTest extends BaseTest {
    private FlipkartHomePage homePage;
    private SearchResultsPage searchResultsPage;
    private ProductPage productPage;
    private String originalWindow;
    private static final By RESULTS_LOCATOR = By.xpath("(.//*[@class=\"RG5Slk\"])");

    @Test(priority = 1, description = "Test: Cart Validation with Multiple Products")
    public void testCompleteCartValidation() {
        System.out.println("\n========== CART VALIDATION TEST STARTED ==========\n");
        
        driver.navigate().to(ConfigReader.getURL());
        originalWindow = driver.getWindowHandle();
        homePage = new FlipkartHomePage(driver);
        searchResultsPage = new SearchResultsPage(driver);
        productPage = new ProductPage(driver);

        String[] products = { "samsung s24 ultra", "apple 17", "oneplus nord", "whirlpool ac 1.5 ton" };
        int[][] prices = new int[products.length][2];
        int expectedTotal = 0;

        // Add each product and calculate total
        for (int i = 0; i < products.length; i++) {
            addProduct(products[i], i, prices);
            expectedTotal += prices[i][0] + prices[i][1];
        }

        // Validate final total
        int actualTotal = productPage.getCartFinalPrice();
        Assert.assertEquals(actualTotal, expectedTotal, "Cart total mismatch");
        
        System.out.println("\nCart Validation PASSED!");
        System.out.println("Expected: Rs " + expectedTotal + " | Actual: Rs " + actualTotal);
        BrowserUtils.takeScreenShot(driver, "TC_003_CartValidation");

        driver.close();
        driver.switchTo().window(originalWindow);
    }

    private void addProduct(String searchTerm, int index, int[][] prices) {
        if (index > 0) {
            goBackToHome();
            homePage.clearAndSearchProduct(searchTerm);
        } else {
            homePage.searchProduct(searchTerm);
        }

        BrowserUtils.waitForElementVisible(driver, RESULTS_LOCATOR);
        prices[index][0] = searchResultsPage.getFirstProductPriceFromResults();
        
        searchResultsPage.clickFirstProduct();
        BrowserUtils.switchToWindowByTitle(driver, searchTerm);
        prices[index][1] = productPage.getAdditionalPrice();
        
        productPage.addToCart();
        System.out.println("Added " + searchTerm + " | Base: Rs " + prices[index][0] + 
                         " + Charges: Rs " + prices[index][1]);
    }

    private void goBackToHome() {
        driver.close();
        driver.switchTo().window(originalWindow);
        driver.navigate().to(ConfigReader.getURL());
        BrowserUtils.waitForElementVisible(driver, By.xpath("//*[@name=\"q\"]"));
    }
}
