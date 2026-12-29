package com.princeautomation.driverfactory;

import com.microsoft.playwright.Browser;
import com.microsoft.playwright.BrowserType;
import com.microsoft.playwright.Playwright;

public interface PlaywrightBrowser {

    Browser createBrowser(Playwright playwright, BrowserType.LaunchOptions options);
}