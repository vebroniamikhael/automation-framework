package com.saucedemo.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class CheckoutPage {
    //driver
   WebDriver driver;

    //constructor
    public CheckoutPage (WebDriver driver){
        this.driver=driver;
    }
    //locator
    By firstname=
            By.id("first-name");
    By lastname=
            By.id("last-name");
    By zipcode=
            By.id("postal-code");

    By continuebtn=
            By.id("continue");




    //methods
    public void enterFirstName(String fName){
        driver.findElement(firstname).sendKeys(fName);
    }
    public void enterLastName(String lName){
        driver.findElement(lastname).sendKeys(lName);
    }
    public void enterZipCode(String zCode){
        driver.findElement(zipcode).sendKeys(zCode);
    }
    public void clickContinue(){
        driver.findElement(continuebtn).click();
    }

    public void enterCheckoutInformation(
            String fName,
            String lName,
            String zCode
    ){
        enterFirstName(fName);
        enterLastName( lName);
        enterZipCode(zCode);
        clickContinue();

    }
    By errorMessage = By.cssSelector("[data-test='error']");
    public String getErrorMessage(){

        return driver.findElement(errorMessage).getText();
    }

}
