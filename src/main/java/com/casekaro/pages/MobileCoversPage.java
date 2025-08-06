package com.casekaro.pages;

import com.microsoft.playwright.ElementHandle;
import com.microsoft.playwright.Locator;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.options.AriaRole;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Comparator;

public class MobileCoversPage {
    private Page page;

    public MobileCoversPage(Page page) {
        this.page = page;
    }

    public Page getPage() {
        return this.page;
    }

    public Page clickBrand(String brandName) {
        page.getByRole(AriaRole.BUTTON, new Page.GetByRoleOptions().setName(brandName)).click();
        page.waitForTimeout(3000);  
        
        if (page.context().pages().size() > 1) {
            this.page = page.context().pages().get(1);
            this.page.waitForLoadState();
            this.page.waitForTimeout(2000);
        }
        return page;
    }

    public void SearchContent(String text){
        Locator searchBox = page.locator("#search-bar-cover-page");
        searchBox.fill(text);
    }

    public void selectProduct(String productName) {
        page.getByText(productName, new Page.GetByTextOptions().setExact(true)).click();
        this.page.waitForLoadState();  
    }
        
    public void applyAvailabilityFilter(String filterName) {
        page.locator(".facets__summary-label", new Page.LocatorOptions().setHasText("Availability")).click();
        page.waitForTimeout(1000);  
        page.locator(".facet-checkbox__text", new Page.LocatorOptions().setHasText(filterName)).nth(0).click();
        this.page.waitForLoadState();  
    }

    public List<Map<String, String>> fetchProductData(int pagesToScrape) {
        List<Map<String, String>> products = new ArrayList<>();
        for (int pageNo = 1; pageNo <= pagesToScrape; pageNo++) {
            page.waitForSelector(".grid__item");
            List<ElementHandle> items = page.querySelectorAll(".grid__item");
            System.out.println("Page " + pageNo + ": Found " + items.size() + " product blocks");

            for (ElementHandle item : items) {
                ElementHandle titleEl = item.querySelector(".card__heading");
                ElementHandle priceEl = item.querySelector(".price__sale .price-item--regular");
                ElementHandle priceEldis = item.querySelector(".price-item--sale");
                ElementHandle imgEl = item.querySelector("img");

                if (titleEl == null || priceEl == null || priceEldis == null) continue;

                String title = titleEl.innerText().trim();
                String discountedPrice = priceEldis.innerText().replaceAll("[^0-9.]", "");
                String actualPrice = priceEl.innerText().replaceAll("[^0-9.]", "");
                String imgUrl = (imgEl != null) ? imgEl.getAttribute("src") : "No image";

                Map<String, String> product = new HashMap<>();
                product.put("title", title);
                product.put("discountedPrice", discountedPrice);
                product.put("actualPrice", actualPrice);
                product.put("imgUrl", imgUrl);
                products.add(product);
            }

            if (pageNo < pagesToScrape) {
                try {
                    String nextPageUrl = page.url().split("\\?")[0] + "?page=" + (pageNo + 1);
                    System.out.println("Navigating to Page " + (pageNo + 1) + ": " + nextPageUrl);
                    page.navigate(nextPageUrl);
                    page.waitForTimeout(3000);  
                } catch (Exception e) {
                    System.out.println("Could not navigate to Page " + (pageNo + 1) + ": " + e.getMessage());
                    break;
                }
            }
        }
        return products;
    }

    public void sortProductsByDiscountedPrice(List<Map<String, String>> products) {
        products.sort(Comparator.comparing(p -> new BigDecimal(p.get("discountedPrice"))));
    }

    public void printProductDetails(List<Map<String, String>> products) {
        System.out.println("\nTotal products collected: " + products.size());
        System.out.println("Fetched details (sorted by discounted price):\n");

        int count = 1;
        for (Map<String, String> product : products) {
            System.out.println("Item " + count++);
            System.out.println("a. Price after discount: ₹" + product.get("discountedPrice"));
            System.out.println("b. Actual Price        : ₹" + product.get("actualPrice"));
            System.out.println("c. Item Description    : " + product.get("title"));
            System.out.println("d. Image URL           : " + product.get("imgUrl"));
            System.out.println("-----------------------------------------------------");
        }
    }
}