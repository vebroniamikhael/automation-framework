package com.saucedemo.tests;

import com.saucedemo.base.BaseClass;
import com.saucedemo.pages.CartPage;
import com.saucedemo.pages.LoginPage;
import com.saucedemo.pages.ProductsPage;
import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

public class CartTest extends BaseClass {
    @BeforeMethod
    public void login (){
        new LoginPage(driver).login("standard_user","secret_sauce");
    }
    @Test(priority = 1)
    public void openCartAndCheckout(){
        ProductsPage productsPage =new ProductsPage(driver);
        productsPage.clickAddToCart();
        productsPage.clickOpenCart();

        CartPage cartPage =new CartPage(driver);
        cartPage.clickCheckout();

        Assert.assertTrue(driver.getCurrentUrl().contains("checkout-step-one"));
    }
    @Test(priority = 2)
    public void openCartAndContinueShopping(){
        ProductsPage productsPage=new ProductsPage(driver);
        productsPage.clickAddToCart();
        productsPage.clickOpenCart();

        System.out.println(driver.getCurrentUrl());

        CartPage cartPage=new CartPage(driver);


        cartPage.clickContinueShoppingBtn();
        Assert.assertTrue(driver.getCurrentUrl().contains("inventory"));
    }
}