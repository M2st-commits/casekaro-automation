package com.casekaro.tests;

import com.casekaro.pages.HomePage;
import com.casekaro.pages.MobileCoversPage;
import com.casekaro.utils.PlaywrightManager;
import com.microsoft.playwright.ElementHandle;
import com.microsoft.playwright.Locator;
import com.microsoft.playwright.Page;
import org.junit.jupiter.api.*;

import java.util.List;
import java.util.Map;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

public class CasekaroE2ETest {

    private static PlaywrightManager playwrightManager;
    private Page page; 
    private HomePage homePage;
    private MobileCoversPage mobileCoversPage;

    @BeforeAll
    static void setupAll() { 
        playwrightManager = new PlaywrightManager();
    }

    @BeforeEach
    void setup() {
        page = playwrightManager.initializePage(false); // Initialize the Page object here
        homePage = new HomePage(page); // Pass the page object to HomePage
        mobileCoversPage = new MobileCoversPage(page); // Pass the page object to MobileCoversPage
    }

    @Test
    @DisplayName("End-to-End Test for Casekaro Product Search and Data Extraction")
    void testCasekaroProductSearchAndDataExtraction() {
        // Step 1: Navigate to Home Page and click "Mobile Covers"
        homePage.navigateToHomePage("https://casekaro.com/");
        
        mobileCoversPage = homePage.clickMobileCovers(); // This now returns MobileCoversPage with potentially new page
        
        mobileCoversPage.SearchContent("apple");

        List<ElementHandle> deviceList =page.querySelectorAll(".brand-name-container:visible");

        assertEquals(deviceList.size(), 1, "Only one brand should be availabe.");
        String brandName = deviceList.get(0).innerText();

        assertEquals(brandName, "Apple","The element inner text should be Apple");

        Page appleProductsPage = mobileCoversPage.clickBrand("Apple");
        assertTrue(appleProductsPage.url().contains("iphone"), "URL should contain 'iphone' after clicking Apple brand.");
                
        validateProductTitles("iphone");

        // Step 3: Click "iPhone 16 Pro"
        String searchValue = "iPhone 16 Pro";

        mobileCoversPage.SearchContent(searchValue);

        List<ElementHandle> modelList =page.querySelectorAll(".brand-name-container:visible");

        assertEquals(modelList.size(), 1, "Only two product should be availabe.");
        
        mobileCoversPage.selectProduct("iPhone 16 Pro");
        assertTrue(mobileCoversPage.getPage().url().contains("iphone-16-pro"), "URL should contain 'iphone-16-pro' after selecting product.");
        // Step 4: Apply 'In stock' filter
        mobileCoversPage.applyAvailabilityFilter("In stock");

        // Step 5 & 6: Fetch data from both pages
        List<Map<String, String>> products = mobileCoversPage.fetchProductData(2);
        assertTrue(products.size() > 0, "Should have fetched at least one product.");

        // Step 7: Sort all data by discounted price (ascending) and print
        mobileCoversPage.sortProductsByDiscountedPrice(products);
        mobileCoversPage.printProductDetails(products);
    }

    public void validateProductTitles(String expectedKeyword) {
        List<ElementHandle> titles = page.querySelectorAll("h2.product-title");
        for (ElementHandle title : titles) {
            String text = title.innerText().toLowerCase();
            if (!text.contains(expectedKeyword.toLowerCase())) {
                Assertions.fail("Found non-" + expectedKeyword + " product: " + text);
            }
        }
    }

    @AfterEach
    void tearDown() {
        playwrightManager.close();
    }

    @AfterAll
    static void tearDownAll() {
    }
}
