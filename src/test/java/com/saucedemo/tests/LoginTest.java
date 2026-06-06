package com.saucedemo.tests;

import com.saucedemo.base.BaseClass;
import com.saucedemo.pages.LoginPage;
import io.qameta.allure.Description;
import io.qameta.allure.Owner;
import io.qameta.allure.Severity;
import io.qameta.allure.SeverityLevel;
import org.testng.Assert;
import org.testng.annotations.Test;

public class LoginTest extends BaseClass {
    @Description("This test case verify that user logged in successfully ")
    @Severity(SeverityLevel.CRITICAL)
    @Owner("vebronia")
    @Test
    public void validLogin(){
        LoginPage loginPage=new LoginPage(driver);
        loginPage.login(
                "standard_user",
                "secret_sauce"

        );
        String actualUrl=driver.getCurrentUrl();
        Assert.assertTrue(actualUrl.contains("inventory.html"));

        //loginPage.EnterUsername("standard_user");
      //  loginPage.EnterPassword("secret_sauce");
       // loginPage.Clicklogin();
    }
    @Test
    //wrong username and wrong password
    public void inValidLogin() {
        LoginPage loginPage = new LoginPage(driver);
        loginPage.login(
                "wrong_user",
                "wrong_password"
        );
        String actualMessage = loginPage.getErrorMessage();
        String expectMessage =
                "Epic sadface: Username and password do not match any user in this service";
        Assert.assertEquals(actualMessage, expectMessage);


    }
    @Test
    //empty username
    public void invalidLoginWithEmptyUserName(){
        LoginPage loginPage=new LoginPage(driver);
        loginPage.login("",
                "secret_sauce");
        String actualMessage = loginPage.getErrorMessage();
        String expectMessage =
              "Epic sadface: Username is required";
        Assert.assertEquals(actualMessage, expectMessage);


    }
    @Test
    //empty password
    public void invalidLoginWithEmptyPassword(){
        LoginPage loginPage=new LoginPage(driver);
        loginPage.login("standard_user",
                "");
       String actualMessage= loginPage.getErrorMessage();
       String expectMessage="Epic sadface: Password is required";
        Assert.assertEquals(actualMessage, expectMessage);
    }
}
