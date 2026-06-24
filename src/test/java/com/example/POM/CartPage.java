package com.example.POM;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class CartPage {
    WebDriver driver ;

    By BackpackBtn = By.id("item_4_title_link");
    By BikeLightBtn = By.id("item_0_title_link");
    By RmvBackPackBtn = By.id("remove-sauce-labs-backpack");
    By RmvBikeLightBtn = By.id("remove-sauce-labs-bike-light");
    By ContinueShopBtn = By.id("continue-shopping");
    By CheckOutBtn = By.id("checkout");

    public CartPage(WebDriver driver){
        this.driver = driver;
    }
    public void RmvBackpack(){
        driver.findElement(RmvBackPackBtn).click();
    }
    public void RmvBikeLight(){
        driver.findElement(RmvBikeLightBtn).click();
    }
    public void ClickContinueShop(){
        driver.findElement(ContinueShopBtn).click();
    }
    public void ClickCheckOut(){
        driver.findElement(CheckOutBtn).click();
    }
    public boolean CheckBackVisible(){
        return driver.findElement(BackpackBtn).isDisplayed();
    }
    public boolean CheckBLiteVisible(){
        return driver.findElement(BikeLightBtn).isDisplayed();
    }
    
}
