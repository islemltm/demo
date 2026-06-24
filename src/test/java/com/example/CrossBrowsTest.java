package com.example;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.time.Duration;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
public class CrossBrowsTest{
    WebDriver driver; // var global
    @BeforeEach
    public void Setup(){
        //cross browsing
        String nav = System.getProperty("browser","chrome");
        switch (nav){
            case "firefox":
                driver = new FirefoxDriver();
                break ;
            case "chrome":
                driver = new ChromeDriver();
                break ;
            case "edge":
                System.setProperty(
                "webdriver.edge.driver",
                "C:\\Users\\islem\\Desktop\\webDriver\\msedgedriver.exe");
                driver = new EdgeDriver();
                break ;
            default:
                driver = new ChromeDriver();
                break ;
        }
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10)); //attente implicite (globale)
        // driver = new ChromeDriver();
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
        // WebDriver driver=new ChromeDriver();  
        // driver.get("https://www.saucedemo.com/");
        driver.findElement(By.id("user-name")).sendKeys("standard_user");
        driver.findElement(By.id("password")).sendKeys("secret_sauce");
        driver.findElement(By.id("login-button")).click();
        // Attente explicite (spécifique)
        // WebDriverWait wait = new WebDriverWait(driver,Duration.ofSeconds(15));
        // wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("login-button"))).click();
        /******************** */ 
        assertEquals("https://www.saucedemo.com/inventory.html",driver.getCurrentUrl());
    }
    @Test
    @Tag("regress")
    public void LoginInvalide(){
        // WebDriver driver=new ChromeDriver();  
        // driver.get("https://www.saucedemo.com/");
        driver.findElement(By.id("user-name")).sendKeys("stanSdard_user");
        driver.findElement(By.id("password")).sendKeys("secretS_sauce");
        driver.findElement(By.id("login-button")).click();
        String ErrMsg = driver.findElement(By.cssSelector("[data-test='error']")).getText();
        assertEquals("Epic sadface: Username and password do not match any user in this service",ErrMsg);
        assertTrue(driver.findElement(By.cssSelector("[data-test='error']")).isDisplayed());
    }

}
