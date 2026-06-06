package com.saucedemo.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class LoginPage {

  WebDriver driver;
    By username=By.id("user-name");
    By password=By.id("password");
    By loginbutton=By.id("login-button");


    public LoginPage(WebDriver driver){
        this.driver=driver;

    }

     public void enterUsername (String user){
        driver.findElement(username).sendKeys(user);
     }


    public void enterPassword (String pass){
       driver.findElement(password).sendKeys(pass);
   }
   public void clickLogin(){
       driver.findElement(loginbutton).click();
  }

//Business method
public void login(String user,String pass){
    enterUsername(user);
    enterPassword(pass);
    clickLogin();
}
//validation
By errorMessage = By.cssSelector("[data-test='error']");
    public String getErrorMessage(){

        return driver.findElement(errorMessage).getText();
    }

}

