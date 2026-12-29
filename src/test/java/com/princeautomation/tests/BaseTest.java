package com.princeautomation.tests;


import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;

import com.microsoft.playwright.Page;
import com.princeautomation.driverfactory.DriverManager;

public class BaseTest {
    Page page;

    @BeforeMethod
    public void setUp() {
        page=DriverManager.initDriver("chromium", false);
    
    }

    @AfterMethod
    public void tearDown() {
        DriverManager.quitDriver();
    }
    
}
