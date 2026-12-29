package com.princeautomation.driverfactory;

import com.microsoft.playwright.Browser;
import com.microsoft.playwright.BrowserType;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.Playwright;

public class DriverManager {
    private static Page page;
    
    public static Page initDriver(String browserName,boolean headless){
        Playwright playwright = Playwright.create();
        BrowserType.LaunchOptions launchOptions= new BrowserType.LaunchOptions().setHeadless(headless);
        BrowserEnum browserType = BrowserEnum.valueOf(browserName.toUpperCase());
        Browser browser= BrowserFactory.getBrowser(browserType).createBrowser(playwright, launchOptions);
        page=browser.newPage();
        return page;
    }


    public static void quitDriver(){
        page.close();
       
    }
}
