package com.saucedemo.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class LogoutPage {
  WebDriver driver;
    public LogoutPage ( WebDriver driver){
        this.driver=driver;
    }
    By menuBar=
            By.id("react-burger-menu-btn");
    By logoutBtn=
            By.id("logout_sidebar_link");
    By userName=
            By.id("user-name");
    By password=
            By.id("password");

    public void clickMenuBar (){
        driver.findElement(menuBar).click();
    }
    public void clickLogoutBtn(){
        driver.findElement(logoutBtn).click();

    }

}
