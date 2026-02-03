package org.automation.testing.tests.flipkart.product;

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
 * Test Case TC_002: Product Details Functionality
 * 
 * Description: Tests the ability to view product details and prices
 *
 */
public class TC_002_ProductDetailsTest extends BaseTest {
    private FlipkartHomePage homePage;
    private SearchResultsPage searchResultsPage;
    private ProductPage productPage;
    private String originalWindow;
    private static final By RESULTS_LOCATOR = By.xpath("(.//*[@class=\"RG5Slk\"])");

    @Test(priority = 1, description = "Test 1: View Samsung S25 Product Details")
    public void testViewSamsungProductDetails() {
        System.out.println("\n========== PRODUCT DETAILS TEST STARTED ==========\n");
        System.out.println(">>> TEST 1: Viewing Samsung S25 Product Details...");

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

        // Assert price is valid
        Assert.assertTrue(price > 0, "Failed: Product price not found");
        BrowserUtils.takeScreenShot(driver, "TC_002_Test_1_SamsungProductDetails");
        

        // Cleanup
        driver.close();
        driver.switchTo().window(originalWindow);
    }

    @Test(priority = 2, description = "Test 2: View Apple iPhone 17 Product Details")
    public void testViewAppleProductDetails() {
        System.out.println("\n>>> TEST 2: Viewing Apple iPhone 17 Product Details...");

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

        // Assert price is valid
        Assert.assertTrue(price > 0, "Failed: Product price not found");
        BrowserUtils.takeScreenShot(driver, "TC_002_Test_2_AppleProductDetails");

        // Cleanup
        driver.close();
        driver.switchTo().window(originalWindow);
    }

    @Test(priority = 3, description = "Test 3: View OnePlus Nord Product Details")
    public void testViewOnePlusProductDetails() {
        System.out.println("\n>>> TEST 3: Viewing OnePlus Nord Product Details...");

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

        // Assert price is valid
        Assert.assertTrue(price > 0, "Failed: Product price not found");
        BrowserUtils.takeScreenShot(driver, "TC_002_Test_3_OnePlusProductDetails");

        // Cleanup
        driver.close();
        driver.switchTo().window(originalWindow);
    }

    @Test(priority = 4, description = "Test 4: View HP i7 13th Generation Laptop Details")
    public void testViewHPLaptopProductDetails() {
        System.out.println("\n>>> TEST 4: Viewing HP i7 13th Generation Laptop Details...");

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

        // Assert price is valid
        Assert.assertTrue(price > 0, "Failed: Product price not found");
        BrowserUtils.takeScreenShot(driver, "TC_002_Test_4_HPLaptopProductDetails");

        // Cleanup
        driver.close();
        driver.switchTo().window(originalWindow);
    }
}
