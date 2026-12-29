package com.princeautomation.driverfactory;

public class BrowserFactory {

    public static PlaywrightBrowser getBrowser(BrowserEnum browserType) {
        switch (browserType) {
            case CHROMIUM:
                return new ChromiumBrowser();
            case FIREFOX:
                return new FirefoxBrowser();
            case WEBKIT:
                return new WebkitBrowser();
            default:
                throw new IllegalArgumentException("Invalid browser type: " + browserType);
        }
    }
    
}
