package com.princeautomation.pages;

import com.microsoft.playwright.Page;


public class BasePage {
    Page page;

    public BasePage(Page page) {
        this.page = page;
    }

    public void navigateToUrl(String url) {
        page.navigate(url);
    }
    
}
