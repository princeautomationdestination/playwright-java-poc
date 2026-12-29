package com.princeautomation.driverfactory;

import com.microsoft.playwright.Browser;
import com.microsoft.playwright.BrowserType;
import com.microsoft.playwright.Playwright;

public class WebkitBrowser implements PlaywrightBrowser {

    @Override
    public Browser createBrowser(Playwright playwright, BrowserType.LaunchOptions options) {
        return playwright.webkit().launch(options);
    }

    
}
