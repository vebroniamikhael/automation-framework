package com.saucedemo.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class ProductsPage {
    //driver
  WebDriver driver;

    //constructor

    public ProductsPage(WebDriver driver) {
        this.driver = driver;

    }

    //locator
    By addToCartButton =
            By.id("add-to-cart-sauce-labs-backpack");
    By cartBadge =
            By.className("shopping_cart_badge");
    By removeBtn =
            By.id("remove-sauce-labs-backpack");
    By openCart =
            By.className("shopping_cart_link");

    //methods
    public void clickAddToCart() {
        driver.findElement(addToCartButton).click();

    }

    public String getCartBadgeNumber() {
        return driver.findElement(cartBadge).getText();

    }

    public void clickRemove() {
        driver.findElement(removeBtn).click();
    }

   public boolean isCartBadgeDisplayed() {
        return driver.findElements(cartBadge).size() > 0;
    }

    public void clickOpenCart() {
        driver.findElement(openCart).click();
    }
}

