package org.automation.testing.tests.flipkart.cart;

import org.automation.testing.baseclass.BaseTest;
import org.automation.testing.pages.FlipkartHomePage;
import org.automation.testing.pages.ProductPage;
import org.automation.testing.pages.SearchResultsPage;
import org.automation.testing.utility.BrowserUtils;
import org.automation.testing.utility.ConfigReader;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.testng.Assert;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;
import org.testng.annotations.AfterTest;

/**
 * Test Case TC_004: Cart Total Validation
 * 
 * Description: Tests the complete cart flow with multiple products and
 * validates total price

 */
public class TC_004_CartTotalValidationTest extends BaseTest {
    private WebDriver driver;
    private FlipkartHomePage homePage;
    private SearchResultsPage searchResultsPage;
    private ProductPage productPage;
    private String originalWindow;
    private static final By RESULTS_LOCATOR = By.xpath("(.//*[@class=\"RG5Slk\"])");

    @BeforeTest
    public void setup() {
        setUp();
        driver = getDriver();
        System.out.println("\n========== CART TOTAL VALIDATION TEST STARTED ==========\n");
    }

    @Test(priority = 1, description = "Test: Complete Cart Validation with Multiple Products")
    public void testCompleteCartValidation() {
        System.out.println(">>> STARTING COMPLETE CART VALIDATION TEST...\n");

        driver.navigate().to(ConfigReader.getURL());
        originalWindow = driver.getWindowHandle();
        homePage = new FlipkartHomePage(driver);
        searchResultsPage = new SearchResultsPage(driver);
        productPage = new ProductPage(driver);

        // Store product details
        int[][] productPrices = new int[4][2]; // [price, additional]
        String[] productNames = { "samsung s25 ultra", "apple 17", "oneplus nord", "hp i7 13th generation" };

        // Add 4 products to cart
        for (int i = 0; i < productNames.length; i++) {
            addProductAndStorePrice(productNames[i], i, productPrices);
        }

        // Calculate expected total
        int expectedTotal = 0;
        System.out.println("\n========== PRICE BREAKDOWN ==========");
        for (int i = 0; i < productNames.length; i++) {
            int productTotal = productPrices[i][0] + productPrices[i][1];
            expectedTotal += productTotal;
            System.out.println("Product " + (i + 1) + ": Rs " + productPrices[i][0] +
                    " + Rs " + productPrices[i][1] + " = Rs " + productTotal);
        }

        System.out.println("========================================");
        System.out.println("Expected Total: Rs " + expectedTotal);
        System.out.println("========================================\n");

        // Get actual cart total from last product page
        int actualCartTotal = productPage.getCartFinalPrice();
        System.out.println("Actual Cart Total: Rs " + actualCartTotal);

        // Validate
        Assert.assertEquals(actualCartTotal, expectedTotal,
                "FAILED: Cart total mismatch! Expected: Rs " + expectedTotal +
                        ", Actual: Rs " + actualCartTotal);

        System.out.println("\n PASS: Cart total matches expected total!");
        System.out.println(" Expected: Rs " + expectedTotal);
        System.out.println(" Actual: Rs " + actualCartTotal);

        // Cleanup
        driver.close();
        driver.switchTo().window(originalWindow);
    }

    private void addProductAndStorePrice(String searchTerm, int index, int[][] productPrices) {
        System.out.println("\n>>> Adding Product " + (index + 1) + ": " + searchTerm);

        // Navigate to home if not first product
        if (index > 0) {
            goBackToHome();
            homePage.clearAndSearchProduct(searchTerm);
        } else {
            homePage.searchProduct(searchTerm);
        }

        System.out.println(" Searched for: " + searchTerm);

        // Wait for results
        BrowserUtils.waitForElementVisible(driver, RESULTS_LOCATOR);
        System.out.println(" Search results loaded");

        // IMPORTANT: Fetch product price from search results BEFORE clicking the
        // product
        int price = searchResultsPage.getFirstProductPriceFromResults();
        productPrices[index][0] = price;
        System.out.println(" Product Price (from results): Rs " + price);

        // Click first product
        searchResultsPage.clickFirstProduct();
        System.out.println(" Clicked on first product");

        // Switch to product tab
        BrowserUtils.switchToWindowByTitle(driver, searchTerm);
        System.out.println(" Switched to product details tab");

        // Fetch additional charges from product page (after navigation)
        int additional = productPage.getAdditionalPrice();
        productPrices[index][1] = additional;
        System.out.println(" Additional Charges: Rs " + additional);

        // Wait 2 seconds on product page, then add to cart
       

        productPage.addToCart();
        System.out.println(" Added to cart");
    }

    private void goBackToHome() {
        // Close current product tab
        driver.close();
        // Switch back to original home window
        driver.switchTo().window(originalWindow);
        // Navigate back to home page
        driver.navigate().to(ConfigReader.getURL());
        // Wait for search box to be visible
        BrowserUtils.waitForElementVisible(driver, By.xpath("//*[@name=\"q\"]"));
    }

    @AfterTest
    public void teardown() {
        tearDown();
        System.out.println("\n========== CART TOTAL VALIDATION TEST COMPLETED ==========\n");
    }
}
