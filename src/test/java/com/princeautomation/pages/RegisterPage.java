package com.princeautomation.pages;

import com.microsoft.playwright.Locator;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.options.AriaRole;

public class RegisterPage extends BasePage {
    // private Page page;
    private Locator userName;
    private Locator email;
    private Locator age;
    private Locator password;
    private Locator acceptTerms;
    private Locator createAccount;

    public RegisterPage(Page page){
        super(page);
        this.userName = page.getByLabel("Username (lowercase letters and digits, 3 to 20)");
        this.email = page.getByRole(AriaRole.TEXTBOX, new Page.GetByRoleOptions().setName("Email"));
        this.age=page.getByRole(AriaRole.SPINBUTTON, new Page.GetByRoleOptions().setName("Age (18 to 120)"));
        this.password=page.getByRole(AriaRole.TEXTBOX, new Page.GetByRoleOptions().setName("Password (at least 8 characters)"));
        this.acceptTerms=page.getByRole(AriaRole.CHECKBOX, new Page.GetByRoleOptions().setName("I accept the terms"));
        this.createAccount = page.getByRole(AriaRole.BUTTON, new Page.GetByRoleOptions().setName("Create"));

    }
  
    public void registerUser(String userName, String email, String age, String password) {
        this.userName.fill(userName);
        this.email.fill(email);
        this.age.fill(age);
        this.password.fill(password);
        this.acceptTerms.check();
        this.createAccount.click();
    }

   
    
 
    
}
