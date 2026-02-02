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
 * Test Case TC_003: Add to Cart Functionality
 * 
 * Description: Tests the ability to add products to cart

 */
public class TC_003_AddToCartTest extends BaseTest {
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
        System.out.println("\n========== ADD TO CART TEST STARTED ==========\n");
    }

    @Test(priority = 1, description = "Test 1: Add Samsung S25 to Cart")
    public void testAddSamsungToCart() {
        System.out.println(">>> TEST 1: Adding Samsung S25 to Cart...");

        driver.navigate().to(ConfigReader.getURL());
        originalWindow = driver.getWindowHandle();

        homePage = new FlipkartHomePage(driver);
        searchResultsPage = new SearchResultsPage(driver);
        productPage = new ProductPage(driver);

        // Search for product
        homePage.searchProduct("samsung s25 ultra");
        System.out.println(" Searched for: samsung s25 ultra");

        // Wait for results
        BrowserUtils.waitForElementVisible(driver, RESULTS_LOCATOR);
        System.out.println(" Search results loaded");

        // IMPORTANT: Fetch product price from search results BEFORE clicking
        int price = searchResultsPage.getFirstProductPriceFromResults();
        System.out.println(" Product Price (from results): Rs " + price);

        // Click first product
        searchResultsPage.clickFirstProduct();
        System.out.println(" Clicked on first product");

        // Switch to product tab
        BrowserUtils.switchToWindowByTitle(driver, "Samsung Galaxy S25");
        System.out.println(" Switched to product details tab");

        // Get additional price from product page
        int additional = productPage.getAdditionalPrice();
        System.out.println(" Additional Charges: Rs " + additional);

        // Wait 2 seconds before adding to cart
        try {
            Thread.sleep(2000);
        } catch (InterruptedException ie) {
            // ignore
        }

        // Add to cart
        productPage.addToCart();
        System.out.println(" Clicked Add to Cart button");

        // Verify cart total is visible
        int cartTotal = productPage.getCartFinalPrice();
        Assert.assertTrue(cartTotal > 0, "Failed: Cart total not found");
        System.out.println(" Product added to cart successfully");
        System.out.println(" Cart Total: Rs " + cartTotal);

        // Cleanup
        driver.close();
        driver.switchTo().window(originalWindow);
    }

    @Test(priority = 2, description = "Test 2: Add Apple iPhone 17 to Cart")
    public void testAddAppleToCart() {
        System.out.println("\n>>> TEST 2: Adding Apple iPhone 17 to Cart...");

        driver.navigate().to(ConfigReader.getURL());
        originalWindow = driver.getWindowHandle();

        homePage = new FlipkartHomePage(driver);
        searchResultsPage = new SearchResultsPage(driver);
        productPage = new ProductPage(driver);

        // Search for product
        homePage.searchProduct("apple 17");
        System.out.println(" Searched for: apple 17");

        // Wait for results
        BrowserUtils.waitForElementVisible(driver, RESULTS_LOCATOR);
        System.out.println(" Search results loaded");

        // IMPORTANT: Fetch product price from search results BEFORE clicking
        int price = searchResultsPage.getFirstProductPriceFromResults();
        System.out.println(" Product Price (from results): Rs " + price);

        // Click first product
        searchResultsPage.clickFirstProduct();
        System.out.println(" Clicked on first product");

        // Switch to product tab
        BrowserUtils.switchToWindowByTitle(driver, "apple 17");
        System.out.println(" Switched to product details tab");

        // Get additional price from product page
        int additional = productPage.getAdditionalPrice();
        System.out.println(" Additional Charges: Rs " + additional);

        // Wait 2 seconds before adding to cart
        try {
            Thread.sleep(2000);
        } catch (InterruptedException ie) {
            // ignore
        }

        // Add to cart
        productPage.addToCart();
        System.out.println(" Clicked Add to Cart button");

        // Verify cart total is visible
        int cartTotal = productPage.getCartFinalPrice();
        Assert.assertTrue(cartTotal > 0, "Failed: Cart total not found");
        System.out.println(" Product added to cart successfully");
        System.out.println(" Cart Total: Rs " + cartTotal);

        // Cleanup
        driver.close();
        driver.switchTo().window(originalWindow);
    }

    @Test(priority = 3, description = "Test 3: Add OnePlus Nord to Cart")
    public void testAddOnePlusToCart() {
        System.out.println("\n>>> TEST 3: Adding OnePlus Nord to Cart...");

        driver.navigate().to(ConfigReader.getURL());
        originalWindow = driver.getWindowHandle();

        homePage = new FlipkartHomePage(driver);
        searchResultsPage = new SearchResultsPage(driver);
        productPage = new ProductPage(driver);

        // Search for product
        homePage.searchProduct("oneplus nord");
        System.out.println(" Searched for: oneplus nord");

        // Wait for results
        BrowserUtils.waitForElementVisible(driver, RESULTS_LOCATOR);
        System.out.println(" Search results loaded");

        // IMPORTANT: Fetch product price from search results BEFORE clicking
        int price = searchResultsPage.getFirstProductPriceFromResults();
        System.out.println(" Product Price (from results): Rs " + price);

        // Click first product
        searchResultsPage.clickFirstProduct();
        System.out.println(" Clicked on first product");

        // Switch to product tab
        BrowserUtils.switchToWindowByTitle(driver, "oneplus nord");
        System.out.println(" Switched to product details tab");

        // Get additional price from product page
        int additional = productPage.getAdditionalPrice();
        System.out.println(" Additional Charges: Rs " + additional);

        // Wait 2 seconds before adding to cart
        try {
            Thread.sleep(2000);
        } catch (InterruptedException ie) {
            // ignore
        }

        // Add to cart
        productPage.addToCart();
        System.out.println(" Clicked Add to Cart button");

        // Verify cart total is visible
        int cartTotal = productPage.getCartFinalPrice();
        Assert.assertTrue(cartTotal > 0, "Failed: Cart total not found");
        System.out.println(" Product added to cart successfully");
        System.out.println(" Cart Total: Rs " + cartTotal);

        // Cleanup
        driver.close();
        driver.switchTo().window(originalWindow);
    }

    @Test(priority = 4, description = "Test 4: Add HP Laptop to Cart")
    public void testAddHPToCart() {
        System.out.println("\n>>> TEST 4: Adding HP Laptop to Cart...");

        driver.navigate().to(ConfigReader.getURL());
        originalWindow = driver.getWindowHandle();

        homePage = new FlipkartHomePage(driver);
        searchResultsPage = new SearchResultsPage(driver);
        productPage = new ProductPage(driver);

        // Search for product
        homePage.searchProduct("hp i7 13th generation");
        System.out.println(" Searched for: hp i7 13th generation");

        // Wait for results
        BrowserUtils.waitForElementVisible(driver, RESULTS_LOCATOR);
        System.out.println(" Search results loaded");

        // IMPORTANT: Fetch product price from search results BEFORE clicking
        int price = searchResultsPage.getFirstProductPriceFromResults();
        System.out.println(" Product Price (from results): Rs " + price);

        // Click first product
        searchResultsPage.clickFirstProduct();
        System.out.println(" Clicked on first product");

        // Switch to product tab
        BrowserUtils.switchToWindowByTitle(driver, "hp i7 13th generation");
        System.out.println(" Switched to product details tab");

        // Get additional price from product page
        int additional = productPage.getAdditionalPrice();
        System.out.println(" Additional Charges: Rs " + additional);

        // Wait 2 seconds before adding to cart
        try {
            Thread.sleep(2000);
        } catch (InterruptedException ie) {
            // ignore
        }

        // Add to cart
        productPage.addToCart();
        System.out.println(" Clicked Add to Cart button");

        // Verify cart total is visible
        int cartTotal = productPage.getCartFinalPrice();
        Assert.assertTrue(cartTotal > 0, "Failed: Cart total not found");
        System.out.println(" Product added to cart successfully");
        System.out.println(" Cart Total: Rs " + cartTotal);

        // Cleanup
        driver.close();
        driver.switchTo().window(originalWindow);
    }

    @AfterTest
    public void teardown() {
        tearDown();
        System.out.println("\n========== ADD TO CART TEST COMPLETED ==========\n");
    }
}
