# Complete Workflow Diagram: TC_001 → TC_004
## With File Paths, Method Names, and Line Numbers

---

## TEST EXECUTION FLOW

```
┌─────────────────────────────────────────────────────────────────────────┐
│                        TestNG Framework Starts                          │
└─────────────────────────┬───────────────────────────────────────────────┘
                          │
                          ▼
┌─────────────────────────────────────────────────────────────────────────┐
│ TC_001_SearchProductTest (or TC_002/TC_003/TC_004)                      │
│ File: src/test/java/.../flipkart/search/TC_001_SearchProductTest.java   │
│                                                                          │
│ @BeforeTest annotation (Line 28)                                        │
└─────────────────────────┬───────────────────────────────────────────────┘
                          │
                          ▼
┌─────────────────────────────────────────────────────────────────────────┐
│ TC_001_SearchProductTest.setup()  [Line 29-32]                          │
│   ├─ setUp()  ◄─────┐                                                   │
│   │                 │                                                   │
│   └─ getDriver()    │                                                   │
│                     │                                                   │
│  ┌──────────────────┴──────────────────────────────────────────────┐    │
│  │                                                                 │    │
│  └──► BaseTest.setUp()  [Line 18-28]                              │    │
│       File: src/main/java/.../baseclass/BaseTest.java              │    │
│       ┌─────────────────────────────────────────────────┐          │    │
│       │ Line 19: Create ChromeOptions                  │          │    │
│       │ Line 20-22: Add arguments & options            │          │    │
│       │ Line 24: driver = new ChromeDriver(options)    │          │    │
│       │ Line 26: driver.manage().window().maximize()   │          │    │
│       │ Line 28: driver.manage().timeouts()...         │          │    │
│       │ Line 29: ...implicitlyWait(10 sec)             │          │    │
│       │ Line 30: ...pageLoadTimeout(20 sec)            │          │    │
│       └─────────────────────────────────────────────────┘          │    │
│                                                                     │    │
│  ◄──────────────────────────────────────────────────────────────────    │
│       WebDriver instance created and ready                              │
└─────────────────────────┬───────────────────────────────────────────────┘
                          │
                          ▼
┌─────────────────────────────────────────────────────────────────────────┐
│ @Test Method Starts  (e.g., testSearchSamsungS25 at Line 48)            │
│ TC_001_SearchProductTest.testSearchSamsungS25()                         │
└─────────────────────────┬───────────────────────────────────────────────┘
                          │
                          ▼
┌─────────────────────────────────────────────────────────────────────────┐
│ Line 50-51: driver.navigate().to(ConfigReader.getURL())                 │
│                                ▲                                        │
│                                │                                        │
│         ┌──────────────────────┴────────────────────────┐               │
│         │                                                │               │
│         │ ConfigReader.getURL()  [Line 31]              │               │
│         │ File: src/main/java/.../utility/ConfigReader  │               │
│         │ ┌──────────────────────────────────────────┐  │               │
│         │ │ Line 14-23: Static block loads           │  │               │
│         │ │   properties = new Properties()          │  │               │
│         │ │   configPath = System.getProperty(...)  │  │               │
│         │ │   FileInputStream reads config.props    │  │               │
│         │ │   properties.load(fileInputStream)      │  │               │
│         │ │                                          │  │               │
│         │ │ Line 31: return properties.getProperty  │  │               │
│         │ │          ("URL") = "https://flipkart..."│  │               │
│         │ └──────────────────────────────────────────┘  │               │
│         │                                                │               │
│         └────────────────────────────────────────────────┘               │
│                                                                          │
│  Result: URL fetched and page loaded                                    │
└─────────────────────────┬───────────────────────────────────────────────┘
                          │
                          ▼
┌─────────────────────────────────────────────────────────────────────────┐
│ Line 53: homePage = new FlipkartHomePage(driver)                        │
│          FlipkartHomePage Constructor [Line 23]                         │
│          File: src/main/java/.../pages/FlipkartHomePage.java            │
│          ┌──────────────────────────────────────────────────┐           │
│          │ Line 23-24:                                      │           │
│          │   this.driver = driver                           │           │
│          │   PageFactory.initElements(driver, this)         │           │
│          └──────────────────────────────────────────────────┘           │
└─────────────────────────┬───────────────────────────────────────────────┘
                          │
                          ▼
┌─────────────────────────────────────────────────────────────────────────┐
│ Line 57: homePage.searchProduct(searchTerm)                             │
│          FlipkartHomePage.searchProduct(String)  [Line 26]              │
│          File: src/main/java/.../pages/FlipkartHomePage.java            │
│          ┌──────────────────────────────────────────────────┐           │
│          │ Line 27-28: Wait for search box clickable        │           │
│          │   new WebDriverWait(driver, WAIT)                │           │
│          │   .until(ExpectedConditions.elementToBeClickable │           │
│          │          (By.xpath("//*[@name=\"q\"]")))         │           │
│          │                                                  │           │
│          │ Line 29: searchBox.sendKeys(productName +       │           │
│          │          Keys.ENTER)                            │           │
│          │   → Types "samsung s25 ultra" and presses Enter │           │
│          └──────────────────────────────────────────────────┘           │
│                                                                          │
│  Result: Search results page loaded                                     │
└─────────────────────────┬───────────────────────────────────────────────┘
                          │
                          ▼
┌─────────────────────────────────────────────────────────────────────────┐
│ Line 62: BrowserUtils.waitForElementVisible(driver, RESULTS_LOCATOR)    │
│          BrowserUtils.waitForElementVisible(...)  [Line 14]             │
│          File: src/main/java/.../utility/BrowserUtils.java             │
│          ┌──────────────────────────────────────────────────┐           │
│          │ Line 14-15:                                      │           │
│          │   new WebDriverWait(driver, WAIT)                │           │
│          │   .until(ExpectedConditions.                     │           │
│          │           visibilityOfElementLocated(locator))   │           │
│          │   Timeout: 5 seconds (WAIT = Duration.ofSeconds(5))         │           │
│          │   Locator: (.//*[@class="RG5Slk"])              │           │
│          └──────────────────────────────────────────────────┘           │
│                                                                          │
│  Result: Results confirmed visible                                      │
└─────────────────────────┬───────────────────────────────────────────────┘
                          │
                          ▼
┌─────────────────────────────────────────────────────────────────────────┐
│ Line 66-67: Assert results count > 0                                    │
│             Test PASSES if results found                                │
└─────────────────────────┬───────────────────────────────────────────────┘
                          │
                          ▼
┌─────────────────────────────────────────────────────────────────────────┐
│ @AfterTest annotation  (Line 125)                                       │
│ TC_001_SearchProductTest.teardown()  [Line 126-129]                     │
│   └─ tearDown()                                                         │
│       ▼                                                                 │
│ BaseTest.tearDown()  [Line 35-38]                                       │
│ ┌──────────────────────────────────────┐                               │
│ │ Line 36-37:                          │                               │
│ │ if (driver != null) {                │                               │
│ │   driver.quit()                      │                               │
│ │ }                                    │                               │
│ └──────────────────────────────────────┘                               │
│                                                                          │
│ Browser session closed                                                  │
└─────────────────────────────────────────────────────────────────────────┘
```

---

## DETAILED TC_004 WORKFLOW (Multi-Product Cart Validation)

```
TC_004_CartTotalValidationTest.testCompleteCartValidation()  [Line 48-90]
File: src/test/java/.../flipkart/cart/TC_004_CartTotalValidationTest.java

┌─────────────────────────────────────────────────────────────┐
│ INITIALIZATION                                              │
│ ═══════════════════════════════════════════════════════════ │
│ Line 49: driver.navigate().to(ConfigReader.getURL())       │
│          → Navigates to https://flipkart.com                │
│                                                             │
│ Line 50: originalWindow = driver.getWindowHandle()         │
│          → Store home window handle for later switching     │
│                                                             │
│ Line 51-53: Create page objects                            │
│   homePage = new FlipkartHomePage(driver)                  │
│   searchResultsPage = new SearchResultsPage(driver)        │
│   productPage = new ProductPage(driver)                    │
│                                                             │
│ Line 55-56: Initialize arrays for storing prices          │
│   int[][] productPrices = new int[4][2]                   │
│   String[] productNames = {...}                            │
└─────────────────────────┬───────────────────────────────────┘
                          │
                          ▼
┌─────────────────────────────────────────────────────────────┐
│ MAIN LOOP: For each product (4 iterations)                 │
│ Line 59: for (int i = 0; i < productNames.length; i++)    │
│                                                             │
│ ITERATION 1: "samsung s25 ultra"  (i=0)                    │
│ ═══════════════════════════════════════════════════════════ │
│                                                             │
│ [Line 63] addProductAndStorePrice(productNames[0], 0, ...) │
│           ▼                                                │
│ ┌─────────────────────────────────────────────────────┐    │
│ │ addProductAndStorePrice()  [Line 93-132]            │    │
│ │                                                     │    │
│ │ Line 99: if (index > 0) → FALSE (index = 0)        │    │
│ │ Line 102: homePage.searchProduct(searchTerm)       │    │
│ │   ┌──────────────────────────────────────────┐     │    │
│ │   │ Wait for search box clickable (10s)      │     │    │
│ │   │ searchBox.sendKeys("samsung s25 ultra"  │     │    │
│ │   │                   + Keys.ENTER)          │     │    │
│ │   └──────────────────────────────────────────┘     │    │
│ │                                                     │    │
│ │ Line 107: BrowserUtils.waitForElementVisible()     │    │
│ │   ┌──────────────────────────────────────────┐     │    │
│ │   │ Wait for results visible (5s timeout)    │     │    │
│ │   │ Locator: (.//*[@class="RG5Slk"])         │     │    │
│ │   └──────────────────────────────────────────┘     │    │
│ │                                                     │    │
│ │ Line 111-112: IMPORTANT! Fetch price BEFORE click  │    │
│ │   int price = searchResultsPage.                   │    │
│ │       getFirstProductPriceFromResults()            │    │
│ │   ▼                                                │    │
│ │   ┌─────────────────────────────────────────┐      │    │
│ │   │ SearchResultsPage.getFirstProductPrice  │      │    │
│ │   │ FromResults()  [Line 28-39]              │      │    │
│ │   │ File: src/main/java/.../pages/          │      │    │
│ │   │       SearchResultsPage.java             │      │    │
│ │   │                                          │      │    │
│ │   │ Line 30: new WebDriverWait(...)          │      │    │
│ │   │   .until(visibilityOfElementLocated(     │      │    │
│ │   │     By.xpath("(//*[@class=\"hZ3P6w      │      │    │
│ │   │               DeU9vF\"])[1]")))         │      │    │
│ │   │                                          │      │    │
│ │   │ Line 31: .getText()  ← Gets price text  │      │    │
│ │   │ Line 32: .replaceAll("[^0-9]", "")      │      │    │
│ │   │ Line 33: Integer.parseInt(digits)       │      │    │
│ │   │                                          │      │    │
│ │   │ Returns: 116999 (for samsung s25)        │      │    │
│ │   └─────────────────────────────────────────┘      │    │
│ │                                                     │    │
│ │ Line 113: productPrices[0][0] = 116999            │    │
│ │                                                     │    │
│ │ Line 116: searchResultsPage.clickFirstProduct()    │    │
│ │   ▼                                                │    │
│ │   ┌─────────────────────────────────────────┐      │    │
│ │   │ SearchResultsPage.clickFirstProduct()   │      │    │
│ │   │ [Line 21-23]                            │      │    │
│ │   │                                          │      │    │
│ │   │ Line 22: new WebDriverWait(driver,      │      │    │
│ │   │           WAIT)  ← 3 sec timeout        │      │    │
│ │   │   .until(ExpectedConditions.             │      │    │
│ │   │           elementToBeClickable(         │      │    │
│ │   │   By.xpath("(.//*[@class=\"RG5Slk\"]   │      │    │
│ │   │            )[1]")))                     │      │    │
│ │   │   .click()                              │      │    │
│ │   │                                          │      │    │
│ │   │ → Opens first product in NEW TAB        │      │    │
│ │   └─────────────────────────────────────────┘      │    │
│ │                                                     │    │
│ │ Line 121: BrowserUtils.switchToWindowByTitle()     │    │
│ │   ▼                                                │    │
│ │   ┌─────────────────────────────────────────┐      │    │
│ │   │ BrowserUtils.switchToWindowByTitle()    │      │    │
│ │   │ [Line 18-23]                            │      │    │
│ │   │ File: src/main/java/.../BrowserUtils    │      │    │
│ │   │                                          │      │    │
│ │   │ Line 19-23:                             │      │    │
│ │   │ for (String window :                    │      │    │
│ │   │      driver.getWindowHandles()) {       │      │    │
│ │   │   driver.switchTo().window(window)      │      │    │
│ │   │   if (driver.getTitle().contains(       │      │    │
│ │   │       titleContains))                   │      │    │
│ │   │     return;  ← Switches to product tab  │      │    │
│ │   │ }                                        │      │    │
│ │   │                                          │      │    │
│ │   │ → Focus on "samsung s25 ultra" tab      │      │    │
│ │   └─────────────────────────────────────────┘      │    │
│ │                                                     │    │
│ │ Line 125: int additional =                         │    │
│ │     productPage.getAdditionalPrice()              │    │
│ │   ▼                                                │    │
│ │   ┌─────────────────────────────────────────┐      │    │
│ │   │ ProductPage.getAdditionalPrice()        │      │    │
│ │   │ [Line 54-62]                            │      │    │
│ │   │ File: src/main/java/.../ProductPage     │      │    │
│ │   │                                          │      │    │
│ │   │ Line 56: new WebDriverWait(driver,      │      │    │
│ │   │           Duration.ofSeconds(3))        │      │    │
│ │   │   .until(visibilityOfElementLocated(    │      │    │
│ │   │     ADDITIONAL_PRICE_LOCATOR))          │      │    │
│ │   │   → (//*[@class="Eexxx2"])              │      │    │
│ │   │                                          │      │    │
│ │   │ Line 57: .getText().replaceAll()        │      │    │
│ │   │ Line 58: return digits.isEmpty() ? 0    │      │    │
│ │   │          : Integer.parseInt(digits)     │      │    │
│ │   │                                          │      │    │
│ │   │ Returns: 156 (additional charges)        │      │    │
│ │   └─────────────────────────────────────────┘      │    │
│ │                                                     │    │
│ │ Line 127: productPrices[0][1] = 156               │    │
│ │                                                     │    │
│ │ Line 130-134: Wait 2 seconds                       │    │
│ │   try {                                            │    │
│ │     Thread.sleep(2000)  ← User requested 2 sec    │    │
│ │   } catch (InterruptedException ie) { }           │    │
│ │                                                     │    │
│ │ Line 136: productPage.addToCart()                 │    │
│ │   ▼                                                │    │
│ │   ┌─────────────────────────────────────────┐      │    │
│ │   │ ProductPage.addToCart()  [Line 32-44]   │      │    │
│ │   │ File: src/main/java/.../ProductPage     │      │    │
│ │   │                                          │      │    │
│ │   │ Line 35: new WebDriverWait(driver,      │      │    │
│ │   │           Duration.ofSeconds(10))       │      │    │
│ │   │   .until(ExpectedConditions.             │      │    │
│ │   │           elementToBeClickable(         │      │    │
│ │   │           ADD_TO_CART_BY))              │      │    │
│ │   │   → (//*[@class="dSM5Ub ugg2XR..."]) │      │    │
│ │   │                                          │      │    │
│ │   │ Line 38: driver.findElement(             │      │    │
│ │   │           ADD_TO_CART_BY).click()        │      │    │
│ │   │   → Clicks Add to Cart button            │      │    │
│ │   │                                          │      │    │
│ │   │ Line 41: Thread.sleep(3000)              │      │    │
│ │   │   → Wait 3 seconds for cart to settle    │      │    │
│ │   └─────────────────────────────────────────┘      │    │
│ │                                                     │    │
│ │ → Product 1 added to cart                          │    │
│ │   productPrices[0] = [116999, 156]                 │    │
│ └─────────────────────────────────────────────────────┘    │
│                                                             │
│ ITERATION 2: "apple 17"  (i=1)                             │
│ ═══════════════════════════════════════════════════════════ │
│ Line 99: if (index > 0) → TRUE (index = 1)               │
│ Line 100: goBackToHome()                                 │
│   ▼                                                       │
│   ┌──────────────────────────────────────────┐           │
│   │ goBackToHome()  [Line 145-152]            │           │
│   │                                          │           │
│   │ Line 147: driver.close()                 │           │
│   │   → Close product tab (samsung s25 tab)  │           │
│   │                                          │           │
│   │ Line 149: driver.switchTo().window(      │           │
│   │           originalWindow)                │           │
│   │   → Switch back to HOME window           │           │
│   │                                          │           │
│   │ Line 151: driver.navigate().to(          │           │
│   │           ConfigReader.getURL())         │           │
│   │   → Navigate to https://flipkart.com     │           │
│   │                                          │           │
│   │ Line 153: BrowserUtils.waitForElement    │           │
│   │           Visible(...)                   │           │
│   │   → Wait for search box visible          │           │
│   │     Locator: //*[@name="q"]              │           │
│   └──────────────────────────────────────────┘           │
│                                                             │
│ Line 101: homePage.clearAndSearchProduct("apple 17")      │
│   ▼                                                       │
│   ┌──────────────────────────────────────────┐           │
│   │ FlipkartHomePage.clearAndSearchProduct   │           │
│   │ [Line 31-35]                             │           │
│   │                                          │           │
│   │ Line 33: searchBox.sendKeys(             │           │
│   │   Keys.CONTROL, "a", Keys.BACK_SPACE)   │           │
│   │   → Clear previous search                │           │
│   │                                          │           │
│   │ Line 34: searchBox.sendKeys("apple 17"+ │           │
│   │           Keys.ENTER)                   │           │
│   │   → Type new search and press Enter      │           │
│   └──────────────────────────────────────────┘           │
│                                                             │
│ [Repeat: BrowserUtils.wait... → getFirstProductPrice...) │
│    → getPrice (82900)                                     │
│    → clickFirstProduct() [opens apple 17 product]         │
│    → switchToWindowByTitle("apple 17")                    │
│    → getAdditionalPrice() [returns 156]                   │
│    → Sleep 2s                                             │
│    → addToCart()                                          │
│    → productPrices[1] = [82900, 156]                      │
│                                                             │
│ ITERATION 3 & 4: Similar pattern for "oneplus nord"       │
│                                  and "hp i7 13th gen"     │
│ ═══════════════════════════════════════════════════════════ │
│    productPrices[2] = [33287, 116]                         │
│    productPrices[3] = [67990, 156]                         │
└─────────────────────────────────────────────────────────────┘
                          │
                          ▼
┌─────────────────────────────────────────────────────────────┐
│ CALCULATE EXPECTED TOTAL                                    │
│ Line 66-71: Calculate sum of all productPrices              │
│                                                             │
│ int expectedTotal = 0;                                      │
│ for (int i = 0; i < productNames.length; i++) {            │
│   int productTotal = productPrices[i][0] +                 │
│                      productPrices[i][1]                   │
│   expectedTotal += productTotal                            │
│ }                                                           │
│                                                             │
│ Product 1: 116999 + 156 = 117155                           │
│ Product 2: 82900  + 156 = 83056                            │
│ Product 3: 33287  + 116 = 33403                            │
│ Product 4: 67990  + 156 = 68146                            │
│ ───────────────────────────────────                        │
│ Expected Total = 301760                                    │
└─────────────────────────┬───────────────────────────────────┘
                          │
                          ▼
┌─────────────────────────────────────────────────────────────┐
│ GET ACTUAL CART TOTAL                                       │
│ Line 75: int actualCartTotal =                              │
│              productPage.getCartFinalPrice()                │
│   ▼                                                         │
│   ┌─────────────────────────────────────────────┐           │
│   │ ProductPage.getCartFinalPrice()  [Line 66-73]           │
│   │ File: src/main/java/.../ProductPage         │           │
│   │                                             │           │
│   │ Line 68: new WebDriverWait(driver,          │           │
│   │          Duration.ofSeconds(12))            │           │
│   │   .until(visibilityOfElementLocated(        │           │
│   │     CART_TOTAL_LOCATOR))                    │           │
│   │   → (//*[@class="oyozru"])[2]//span         │           │
│   │                                             │           │
│   │ Line 69: .getText()                         │           │
│   │   → Reads "Rs 301760"                       │           │
│   │                                             │           │
│   │ Line 70: parsePrice(priceString)            │           │
│   │   → Remove non-digits → 301760              │           │
│   │                                             │           │
│   │ Returns: 301760                             │           │
│   └─────────────────────────────────────────────┘           │
│                                                             │
│ actualCartTotal = 301760                                   │
└─────────────────────────┬───────────────────────────────────┘
                          │
                          ▼
┌─────────────────────────────────────────────────────────────┐
│ ASSERTION & RESULT                                          │
│ Line 78-81: Assert.assertEquals(actualCartTotal,            │
│             expectedTotal, msg)                             │
│                                                             │
│ If expectedTotal (301760) == actualCartTotal (301760)      │
│   ✅ TEST PASSES                                            │
│ Else                                                        │
│   ❌ TEST FAILS with message                                │
└─────────────────────────┬───────────────────────────────────┘
                          │
                          ▼
┌─────────────────────────────────────────────────────────────┐
│ CLEANUP                                                     │
│ Line 86: driver.close()  → Close last product tab          │
│ Line 87: driver.switchTo().window(originalWindow)          │
│          → Return to original home window                   │
└─────────────────────────┬───────────────────────────────────┘
                          │
                          ▼
┌─────────────────────────────────────────────────────────────┐
│ @AfterTest teardown()                                       │
│ → driver.quit()  → Close browser session                   │
└─────────────────────────────────────────────────────────────┘
```

---

## QUICK FILE PATH REFERENCE

| Component | File Path | Key Methods & Lines |
|-----------|-----------|---------------------|
| **BaseTest** | `src/main/java/org/automation/testing/baseclass/BaseTest.java` | setUp() L18-30, tearDown() L35-38, getDriver() L41-43 |
| **ConfigReader** | `src/main/java/org/automation/testing/utility/ConfigReader.java` | static block L14-23, getURL() L31 |
| **FlipkartHomePage** | `src/main/java/org/automation/testing/pages/FlipkartHomePage.java` | Constructor L23, searchProduct() L26-29, clearAndSearchProduct() L31-35 |
| **SearchResultsPage** | `src/main/java/org/automation/testing/pages/SearchResultsPage.java` | clickFirstProduct() L21-23, getFirstProductPriceFromResults() L28-39 |
| **BrowserUtils** | `src/main/java/org/automation/testing/utility/BrowserUtils.java` | waitForElementVisible() L14-15, switchToWindowByTitle() L18-23 |
| **ProductPage** | `src/main/java/org/automation/testing/pages/ProductPage.java` | addToCart() L32-44, getProductPrice() L47-53, getAdditionalPrice() L55-62, getCartFinalPrice() L66-73 |
| **TC_001** | `src/test/java/org/automation/testing/tests/flipkart/search/TC_001_SearchProductTest.java` | setup() L29-32, testSearchSamsungS25() L48-67, teardown() L126-129 |
| **TC_002** | `src/test/java/org/automation/testing/tests/flipkart/product/TC_002_ProductDetailsTest.java` | Product detail & price validation tests |
| **TC_003** | `src/test/java/org/automation/testing/tests/flipkart/cart/TC_003_AddToCartTest.java` | Add to cart functionality tests |
| **TC_004** | `src/test/java/org/automation/testing/tests/flipkart/cart/TC_004_CartTotalValidationTest.java` | testCompleteCartValidation() L48-90, addProductAndStorePrice() L93-132, goBackToHome() L145-152 |

---

## KEY XPATHS & LOCATORS USED

| Locator Purpose | XPath | File |
|-----------------|-------|------|
| **Search Box** | `//*[@name="q"]` | FlipkartHomePage.java L27 |
| **Search Results (products)** | `(.//*[@class="RG5Slk"])` | SearchResultsPage.java L22 |
| **First Product Price (in results)** | `(//*[@class="hZ3P6w DeU9vF"])[1]` | SearchResultsPage.java L30 |
| **Additional Charges (on product page)** | `//*[@class="Eexxx2"]` | ProductPage.java L19 |
| **Add to Cart Button** | `//*[@class="dSM5Ub ugg2XR IUmgrZ"]` | ProductPage.java L22 |
| **Cart Total** | `(//*[@class="oyozru"])[2]//span` | ProductPage.java L20 |

---

## EXECUTION TIMING (Approximate)

- **TC_001**: ~30 seconds (5 search tests)
- **TC_002**: ~40 seconds (3 product detail tests)
- **TC_003**: ~50 seconds (4 add-to-cart tests)
- **TC_004**: ~2 minutes (end-to-end multi-product test with waits)

---

## End of Workflow Diagram

