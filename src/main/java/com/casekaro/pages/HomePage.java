package com.casekaro.pages;

import com.microsoft.playwright.Page;
import com.microsoft.playwright.options.AriaRole;

public class HomePage {
    private Page page;

    public HomePage(Page page) {
        this.page = page;
    }

    public void navigateToHomePage(String url) {
        page.navigate(url);
        page.waitForLoadState();
    }

    public MobileCoversPage clickMobileCovers() {
        page.getByRole(AriaRole.LINK, new Page.GetByRoleOptions().setName("Mobile Covers")).click();
        page.waitForLoadState(); 
        return new MobileCoversPage(page);
    }
}