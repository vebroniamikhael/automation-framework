package com.saucedemo.tests;

import com.saucedemo.base.BaseClass;
import com.saucedemo.pages.LoginPage;
import com.saucedemo.pages.LogoutPage;
import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

public class LogoutTest  extends BaseClass {
    @BeforeMethod
    public void validLogin() {
        LoginPage loginPage = new LoginPage(driver);
        loginPage.login(
                "standard_user",
                "secret_sauce"

        );
    }
    @Test
    public void logout(){
        LogoutPage logoutPage=new LogoutPage(driver);
        logoutPage.clickMenuBar();
        logoutPage.clickLogoutBtn();

       Assert.assertTrue(driver.getCurrentUrl().contains("saucedemo"));

    }




}
