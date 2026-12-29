package com.princeautomation.tests;

import java.util.Properties;

import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import com.princeautomation.pages.RegisterPage;
import com.princeautomation.utils.ConfigReader;

public class RegisterTest extends BaseTest {
    RegisterPage registerPage;
    ConfigReader configReader;
    Properties properties;
    
    @BeforeMethod
    public void initializePage(){
         properties=ConfigReader.getInstance().getPropertyInstance();
         registerPage = new RegisterPage(page);
         registerPage.navigateToUrl(properties.getProperty("url"));
    }

    @Test
    public void signup() {
        registerPage.registerUser("Prince", "princeautomationdestination1@gmail.com", "36", "abc@123");
        
    }   
    
}
