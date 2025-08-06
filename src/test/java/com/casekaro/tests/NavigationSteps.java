package com.casekaro.tests;

import com.casekaro.pages.HomePage;
import com.casekaro.pages.MobileCoversPage;
import com.casekaro.utils.PlaywrightManager;
import com.microsoft.playwright.ElementHandle;
import com.microsoft.playwright.Page;
import io.cucumber.java.After;
import io.cucumber.java.Before;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.When;
import io.cucumber.java.en.Then;

import java.util.List;
import java.util.Map;

import org.junit.jupiter.api.Assertions;

public class NavigationSteps {

   private PlaywrightManager playwrightManager;
    private Page page;
    private HomePage homePage;
    private MobileCoversPage mobileCoversPage;
    private List<Map<String, String>> fetchedProducts;

    // Cucumber Hooks for setup/teardown
    @Before
    public void setup() {
        playwrightManager = new PlaywrightManager();
        page = playwrightManager.initializePage(false); 
        homePage = new HomePage(page);
        mobileCoversPage = new MobileCoversPage(page);
    }

    @After
    public void teardown() {
        if (playwrightManager != null) {
            playwrightManager.close();
        }
    }

    @Given("I am on the {string} homepage")
    public void i_am_on_the_homepage(String url) {
        homePage.navigateToHomePage(url);
    }

    @When("I click on {string} link")
    public void i_click_on_link(String linkName) {
        if ("Mobile Covers".equals(linkName)) {
            this.mobileCoversPage = homePage.clickMobileCovers();
        } else {
            Assertions.fail("Link '" + linkName + "' not implemented for clicking in this step.");
        }
    }

    @Then("I should be on the {string} page")
    public void i_should_be_on_the_page(String expectedUrlPart) {
        Assertions.assertTrue(mobileCoversPage.getPage().url().contains(expectedUrlPart),
                   "Expected URL to contain '" + expectedUrlPart + "', but found: " + mobileCoversPage.getPage().url());
    }

    @When("I search for {string} in the product list")
    public void i_search_for_in_the_product_list(String searchKeyword) {
        mobileCoversPage.SearchContent(searchKeyword);
    }

    @Then("I should see a brand named {string} displayed")
    public void i_should_see_a_brand_named_displayed(String expectedBrandName) {
        List<ElementHandle> deviceList = mobileCoversPage.getPage().querySelectorAll(".brand-name-container:visible");

        Assertions.assertEquals(1, deviceList.size(), "Only one brand should be available after search.");
        String brandName = deviceList.get(0).innerText().trim();
        Assertions.assertEquals(expectedBrandName, brandName, "The element inner text should be " + expectedBrandName);
    }

     @When("I click on the {string} brand")
    public void i_click_on_the_brand(String brandName) {
        Page newPage = mobileCoversPage.clickBrand(brandName);
        if (newPage != null && newPage != page) {
            this.page = newPage;
            this.mobileCoversPage = new MobileCoversPage(this.page); 
        }
    }

    @Then("I should be on the {string} products page")
    public void i_should_be_on_the_products_page(String expectedUrlPart) {
        Assertions.assertTrue(mobileCoversPage.getPage().url().contains(expectedUrlPart),
                "Expected URL to contain '" + expectedUrlPart + "', but found: " + mobileCoversPage.getPage().url());
    }

    @When("I search for product model {string}")
    public void i_search_for_product_model(String productModel) {
        mobileCoversPage.SearchContent(productModel);
    }

    @When("I select the product {string}")
    public void i_select_the_product(String productName) {
        mobileCoversPage.selectProduct(productName);
    }

    @Then("I should be on the {string} product details page")
    public void i_should_be_on_the_product_details_page(String expectedUrlPart) {
        Assertions.assertTrue(mobileCoversPage.getPage().url().contains(expectedUrlPart),
                   "URL should contain '" + expectedUrlPart + "' after selecting product.");
    }

    @When("I apply the availability filter {string}")
    public void i_apply_the_availability_filter(String filterName) {
        mobileCoversPage.applyAvailabilityFilter(filterName);
    }

    @When("I fetch product data for {int} pages")
    public void i_fetch_product_data_for_pages(Integer numPages) {
        fetchedProducts = mobileCoversPage.fetchProductData(numPages);
        Assertions.assertTrue(fetchedProducts != null && fetchedProducts.size() > 0,
            "No products fetched from " + numPages + " pages.");
    }

    @When("I sort the products by discounted price")
    public void i_sort_the_products_by_discounted_price() {
        if (fetchedProducts == null || fetchedProducts.isEmpty()) {
            Assertions.fail("No products data available to sort. Make sure 'I fetch product data' step runs first.");
        }
        mobileCoversPage.sortProductsByDiscountedPrice(fetchedProducts);
    }

    @Then("I print the product details")
    public void i_print_the_product_details() {
        if (fetchedProducts == null || fetchedProducts.isEmpty()) {
            Assertions.fail("No products data available to print. Make sure 'I fetch product data' step runs first.");
        }
        mobileCoversPage.printProductDetails(fetchedProducts);
    }

    @Then("at least one product should be displayed")
    public void at_least_one_product_should_be_displayed() {
        Assertions.assertTrue(fetchedProducts != null && fetchedProducts.size() > 0, "No products found or fetched.");
    }
}