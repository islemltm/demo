package com.example;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import com.example.POM.LoginPage ;


public class LoginPomTest {
    WebDriver driver;
    LoginPage lg; 
    @BeforeEach
    public void Setup(){
        driver = new ChromeDriver();
        lg = new LoginPage(driver);       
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
        lg.SaisieUser("standard_user");
        lg.SaisiePass("secret_sauce");
        lg.ClickLgnBtn();
        assertEquals("https://www.saucedemo.com/inventory.html",driver.getCurrentUrl());
    }
    @Test
    @Tag("regress")
    public void LoginInvalide(){
        lg.SaisieUser("WrongUser");
        lg.SaisiePass("WrongPass");
        lg.ClickLgnBtn();
        assertEquals("Epic sadface: Username and password do not match any user in this service",lg.GetErrMsg());
    }
}

    

