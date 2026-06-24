package com.example;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import com.example.PF.LoginPF;

public class LoginPFTest {
    WebDriver driver;
    LoginPF lg; 
    @BeforeEach
    public void Setup(){
        driver = new ChromeDriver();
        lg = new LoginPF(driver);       
        driver.get("https://www.saucedemo.com/");
    }
    @AfterEach
    public void TearDown(){
        if(driver != null){
            driver.quit();
            driver =null;
        }
    }
    @Test
    @Tag("TNR")
    public void LoginValide(){
        lg.LoginUser("standard_user", "secret_sauce");
        assertEquals("https://www.saucedemo.com/inventory.html",driver.getCurrentUrl());
    }
    @Test
    @Tag("regress")
    public void LoginInvalide(){
        lg.LoginUser("WrongUser", "WrongPass");
        assertEquals("Epic sadface: Username and password do not match any user in this service",lg.GetErrMsg());
    }
}

