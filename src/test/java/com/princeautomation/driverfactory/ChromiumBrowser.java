package com.princeautomation.driverfactory;

import com.microsoft.playwright.Browser;
import com.microsoft.playwright.BrowserType;
import com.microsoft.playwright.Playwright;

public class ChromiumBrowser implements PlaywrightBrowser {

    @Override
    public Browser createBrowser(Playwright playwright, BrowserType.LaunchOptions options) {
        return playwright.chromium().launch(options);
    }

    
}
