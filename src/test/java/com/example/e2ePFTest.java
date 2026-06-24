package com.example;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.firefox.FirefoxDriver;

import com.example.PF.CartPF;
import com.example.PF.CheckOut2PF;
import com.example.PF.CheckOutPF;
import com.example.PF.ConfirmationPF;
import com.example.PF.LoginPF;
import com.example.PF.ProductPF;
public class e2ePFTest {
 WebDriver driver;
    LoginPF lg;
    ProductPF pp;
    CartPF cp;
    CheckOutPF cout;
    CheckOut2PF chout;
    ConfirmationPF cnf;
    @BeforeEach
    public void Setup(){
        driver = new FirefoxDriver();
        lg = new LoginPF(driver);     
        pp = new ProductPF(driver);
        cp = new CartPF(driver);  
        cout = new CheckOutPF(driver);
        chout = new CheckOut2PF(driver);
        cnf = new ConfirmationPF(driver);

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
        cout.SaisieFirstName("Samir");
        cout.SaisieLastName("Litim");
        cout.SaisieZipCode("75006");
        cout.ClickContinueBtn();
        assertTrue(chout.CheckBLiteVisible());
        assertEquals("$9.99", chout.GetBikeLightPrice());
        chout.ClickFinishBtn();
        assertEquals("Thank you for your order!", cnf.GetConfMsg());
    }   
}   

