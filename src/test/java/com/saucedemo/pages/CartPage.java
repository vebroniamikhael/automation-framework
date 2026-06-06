package com.saucedemo.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import utils.WaitUtils;

public class CartPage {

 WebDriver driver;

    public CartPage(WebDriver driver) {
        this.driver = driver;
    }

    By checkoutBtn =
            By.id("checkout");
    By continueShoppingBtn =
            By.id("continue-shopping");


    public void clickCheckout() {
        WaitUtils waitUtils=new WaitUtils(driver);
        waitUtils.waitForClickable(checkoutBtn);
        driver.findElement(checkoutBtn).click();

    }

    public void clickContinueShoppingBtn() {
        driver.findElement(continueShoppingBtn).click();

    }
}
