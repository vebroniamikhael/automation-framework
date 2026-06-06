package com.saucedemo.tests;

import com.saucedemo.base.BaseClass;
import com.saucedemo.pages.LoginPage;
import com.saucedemo.pages.ProductsPage;
import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

public class RemoveProductTest extends BaseClass {
    @BeforeMethod
    public void validLogin() {
        LoginPage loginPage = new LoginPage(driver);
        loginPage.login(
                "standard_user",
                "secret_sauce"

        );
    }
    @Test
    public void removeProducts(){
        ProductsPage productsPage=new ProductsPage(driver);
        productsPage.clickAddToCart();


       /* String actualBudge = productsPage.getCartBadgeNumber();
        String expectedBudge = "1";
        Assert.assertEquals(actualBudge, expectedBudge);*/

           productsPage.clickRemove();
            Assert.assertFalse(productsPage.isCartBadgeDisplayed());

    }

    }

