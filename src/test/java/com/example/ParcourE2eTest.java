package com.example;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.firefox.FirefoxDriver;

import com.example.POM.CartPage;
import com.example.POM.LoginPage;
import com.example.POM.ProductPage;

public class ParcourE2eTest {
    WebDriver driver;
    LoginPage lg;
    ProductPage pp;
    CartPage cp;
    @BeforeEach
    public void Setup(){
        driver = new FirefoxDriver();
        lg = new LoginPage(driver);     
        pp = new ProductPage(driver);
        cp = new CartPage(driver);  
        driver.get("https://www.saucedemo.com/");
        lg.LoginUser("standard_user", "secret_sauce");
    }
    @AfterEach
    public void TearDown(){
        if(driver != null){
            driver.quit();
            driver =null;
        }
    }
    @Test
    @Tag("e2e")
    public void ParcourE2E(){
        // assertEquals("https://www.saucedemo.com/inventory.html",driver.getCurrentUrl());
        pp.AddBackPack();
        assertTrue(pp.CheckRmvBackPckVisible());
        assertEquals("1",pp.GetNbrProd());
        pp.ClickCartBtn();
        // assertEquals("https://www.saucedemo.com/cart.html",driver.getCurrentUrl());
        assertTrue(cp.CheckBackVisible());
        cp.RmvBackpack();
        cp.ClickContinueShop();
        assertEquals("https://www.saucedemo.com/inventory.html",driver.getCurrentUrl());
        pp.AddBikeLight();
        pp.CheckRmvBikeLightVisible();
        assertEquals("1",pp.GetNbrProd());
        pp.ClickCartBtn();
        // assertEquals("https://www.saucedemo.com/cart.html",driver.getCurrentUrl());
        assertTrue(cp.CheckBLiteVisible());
        cp.ClickCheckOut();       
        assertEquals("https://www.saucedemo.com/checkout-step-one.html",driver.getCurrentUrl());
    }    
}
