package com.example.POM;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class ProductPage{
    WebDriver driver ;
    By AddBackPackBtn = By.id("add-to-cart-sauce-labs-backpack");
    By RemoveBackPackBtn = By.id("remove-sauce-labs-backpack");
    By AddBikeLightBtn = By.id("add-to-cart-sauce-labs-bike-light");
    By RmvBikeLightBtn = By.id("remove-sauce-labs-bike-light");
    By NbrPruduct = By.cssSelector("[data-test='shopping-cart-badge']");
    By CartIcon = By.cssSelector("[data-test='shopping-cart-link']");

    public ProductPage(WebDriver driver){
        this.driver = driver;
    }
    public void AddBackPack(){
        driver.findElement(AddBackPackBtn).click();
    }
    public void AddBikeLight(){
        driver.findElement(AddBikeLightBtn).click();
    }
    public void ClickCartBtn(){
        driver.findElement(CartIcon).click();
    }
    public String GetNbrProd(){
        return driver.findElement(NbrPruduct).getText();
    }
    public void RemoveBackPack(){
        driver.findElement(RemoveBackPackBtn).click();
    }
    public void RemoveBikeLight(){
        driver.findElement(RmvBikeLightBtn).click();
    }
    public boolean CheckRmvBackPckVisible(){
        return driver.findElement(RemoveBackPackBtn ).isDisplayed();
    }
    public boolean CheckRmvBikeLightVisible(){
        return driver.findElement(RmvBikeLightBtn).isDisplayed();
    }
}