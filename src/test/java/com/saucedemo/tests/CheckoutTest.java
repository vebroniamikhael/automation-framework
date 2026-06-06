package com.saucedemo.tests;

import com.saucedemo.base.BaseClass;
import com.saucedemo.pages.CartPage;
import com.saucedemo.pages.CheckoutPage;
import com.saucedemo.pages.LoginPage;
import com.saucedemo.pages.ProductsPage;
import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;


public class CheckoutTest extends BaseClass {
    @BeforeMethod
    public void login (){
        new LoginPage(driver).login("standard_user","secret_sauce");
    }
   @Test
    public void clickCheckoutBtn(){
        ProductsPage productsPage=new ProductsPage(driver);
        productsPage.clickAddToCart();
        productsPage.clickOpenCart();

        CartPage cartPage =new CartPage(driver);
        cartPage.clickCheckout();
        CheckoutPage checkoutPage=new CheckoutPage(driver);
        checkoutPage.enterCheckoutInformation(
                "test",
                "user",
                "12345"
        );
    }
    //invalid checkout with empty firstname
  @Test
    public void clickCheckoutBtnWithEmptyFirstName(){
        ProductsPage productsPage=new ProductsPage(driver);
        productsPage.clickAddToCart();
        productsPage.clickOpenCart();

        CartPage cartPage =new CartPage(driver);
        cartPage.clickCheckout();
        System.out.println(driver.getCurrentUrl());
        CheckoutPage checkoutPage=new CheckoutPage(driver);
        checkoutPage.enterCheckoutInformation(
                "",
                "user",
                "12345"
        );
        String actual =checkoutPage.getErrorMessage();
        String expected = "Error: First Name is required";

        Assert.assertEquals(actual, expected);
    }
    }


