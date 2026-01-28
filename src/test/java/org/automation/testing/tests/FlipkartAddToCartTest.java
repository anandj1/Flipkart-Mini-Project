package org.automation.testing.tests;

import java.time.Duration;

import org.automation.testing.baseclass.BaseTest;
import org.automation.testing.pages.FlipkartHomePage;
import org.automation.testing.pages.ProductPage;
import org.automation.testing.pages.SearchResultsPage;
import org.automation.testing.utility.BrowserUtils;
import org.automation.testing.utility.ConfigReader;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;
import org.testng.annotations.AfterTest;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

/**
 * Flipkart Add to Cart Test - Automates product search, cart addition, and
 * total validation
 */
public class FlipkartAddToCartTest extends BaseTest {
    private static final By RESULTS_LOCATOR = By.xpath("(.//*[@class=\"RG5Slk\"])");
    private WebDriver driver;
    private FlipkartHomePage homePage;
    private SearchResultsPage searchResultsPage;
    private ProductPage productPage;
    private String originalWindow;

    @BeforeTest
    public void setup() {
        setUp();
        driver = getDriver();
    }
    



    

    private int[] addProductToCart(String searchTerm, int productIndex, String windowTitle, boolean isFirstSearch) {
        if (isFirstSearch) {
            homePage.searchProduct(searchTerm);
        } else {
            goBackToHome();
            homePage.clearAndSearchProduct(searchTerm);
        }

        // REMOVED: Thread.sleep(3000) and Thread.sleep(1500)
        // Use only explicit wait for results to appear (faster and deterministic)
        BrowserUtils.waitForElementVisible(driver, RESULTS_LOCATOR);

        // Click the requested product index (method already waits for clickability)
        searchResultsPage.clickProductByIndex(productIndex);

        // Switch to the product window/tab
        BrowserUtils.switchToWindowByTitle(driver, windowTitle);

        int price = productPage.getProductPrice();
        int additional = productPage.getAdditionalPrice();

        // Add to cart (now includes a post-click wait for cart readiness in ProductPage)
        productPage.addToCart();

        System.out.println(searchTerm + " Price: Rs" + price);
        System.out.println(searchTerm + " Additional Price: Rs" + additional);
        System.out.println(searchTerm + " Total: Rs" + (price + additional));

        return new int[] { price, additional };
    }

    private void goBackToHome() {
        driver.close();
        driver.switchTo().window(originalWindow);
        driver.navigate().to(ConfigReader.getURL());
        new WebDriverWait(driver, Duration.ofSeconds(12))
            .until(ExpectedConditions.presenceOfElementLocated(By.name("q")));
        try {
            Thread.sleep(2000);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
        BrowserUtils.waitForElementVisible(driver, By.xpath("//*[@name=\"q\"]"));
    }

    @Test
    public void testFlipkartAddToCart() {
        driver = getDriver();
        System.out.println("\n========== FLIPKART ADD TO CART TEST ==========\n");
        driver.navigate().to(ConfigReader.getURL());
        originalWindow = driver.getWindowHandle();
        homePage = new FlipkartHomePage(driver);
        searchResultsPage = new SearchResultsPage(driver);
        productPage = new ProductPage(driver);

        // Search and add products
        System.out.println(">>> Searching for Samsung S24 Ultra...");
        int[] samsung = addProductToCart(
                "samsung s24 ultra",
                0,
                "Samsung Galaxy S24 5G (256 GB Storage, 8 GB RAM) Online at Best Price On Flipkart.com",
                true);

        System.out.println(">>> Searching for apple 17...");
        int[] iphone = addProductToCart("apple 17", 0, "apple 17", false);

        System.out.println(">>> Searching for OnePlus Nord...");
        int[] oneplus = addProductToCart("oneplus nord", 1, "oneplus nord", false);

        System.out.println(">>> Searching for hp i7 13th generation...");
        int[] hp = addProductToCart("hp i7 13th generation", 0, "hp i7 13th generation", false);

        // Validate totals
        int samsungTotal = samsung[0] + samsung[1];
        int iphoneTotal = iphone[0] + iphone[1];
        int oneplusTotal = oneplus[0] + oneplus[1];
        int hpTotal = hp[0] + hp[1];
        int finalPrice = samsungTotal + iphoneTotal + oneplusTotal + hpTotal;

        System.out.println("\n========== FINAL VALIDATION ==========");
        System.out.println(" Samsung S24 Ultra: Rs" + samsungTotal);
        System.out.println(" apple 17: Rs" + iphoneTotal);
        System.out.println(" OnePlus Nord: Rs" + oneplusTotal);
        System.out.println(" hp i7 13th generation: Rs" + hpTotal);
        System.out.println(" Calculated Total: Rs" + finalPrice);

        int cartTotal = productPage.getCartFinalPrice();
        System.out.println(" Cart Total: Rs" + cartTotal);
        System.out.println(cartTotal == finalPrice ? "PASS: Cart total matches!" 
                                                   : " FAIL: Cart total mismatch! Expected: Rs" + finalPrice);
        System.out.println("\nTest completed successfully!");
    }

    @AfterTest
    public void teardown() {
        tearDown();
    }
}