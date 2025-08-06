package com.casekaro.utils;

import com.microsoft.playwright.Browser;
import com.microsoft.playwright.BrowserType;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.Playwright;

public class PlaywrightManager {
    private Playwright playwright;
    private Browser browser;
    private Page page;

    public PlaywrightManager() {
        playwright = Playwright.create();
    }

    public Page initializePage(boolean headless) {
        browser = playwright.chromium().launch(new BrowserType.LaunchOptions().setHeadless(headless));
        page = browser.newPage();
        return page;
    }

    public Page getPage() {
        return page;
    }

    public void close() {
        if (browser != null) {
            browser.close();
        }
        if (playwright != null) {
            playwright.close();
        }
    }
}