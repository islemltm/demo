package com.example;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
public class AddProductTest {
    WebDriver driver; // var global
    @BeforeEach
    public void Setup(){
        // pour EDGE 
        // System.setProperty(
        // "webdriver.edge.driver",
        // "C:\\Users\\islem\\Desktop\\webDriver\\msedgedriver.exe");
        driver = new FirefoxDriver();
        driver.get("https://www.saucedemo.com/");
        driver.findElement(By.id("user-name")).sendKeys("standard_user");
        driver.findElement(By.id("password")).sendKeys("secret_sauce");
        driver.findElement(By.id("login-button")).click();
    }
    @AfterEach
    public void TearDown(){
        if(driver != null){
            driver.quit();
            driver =null;
        }
    }
    @Test
    @Tag("Produit")
    public void AddProduct(){
        assertEquals("https://www.saucedemo.com/inventory.html",driver.getCurrentUrl());
        driver.findElement(By.id("add-to-cart-sauce-labs-backpack")).click();
        assertTrue(driver.findElement(By.id("remove-sauce-labs-backpack")).isDisplayed());
        driver.findElement(By.id("add-to-cart-sauce-labs-bike-light")).click();
        assertTrue(driver.findElement(By.id("remove-sauce-labs-bike-light")).isDisplayed());
        String NbrProd = driver.findElement(By.cssSelector("[data-test='shopping-cart-badge']")).getText();
        assertEquals("2", NbrProd);
        driver.findElement(By.cssSelector("[data-test='shopping-cart-link']")).click();
        assertEquals("https://www.saucedemo.com/cart.html",driver.getCurrentUrl());
    }
}
