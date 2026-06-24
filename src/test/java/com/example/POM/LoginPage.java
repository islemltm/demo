package com.example.POM;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class LoginPage{
    WebDriver driver ;
    // locators :
    By Username = By.id("user-name");
    By password = By.id("password");
    By LoginBtn = By.id("login-button");
    By ErrMsg = By.cssSelector("[data-test='error']");
    //constructeur
    public LoginPage(WebDriver driver){
        this.driver = driver;
    }
    // methodes 
    public void SaisieUser(String username){
        driver.findElement(Username).sendKeys(username);
    }
    public void SaisiePass(String pass){
        driver.findElement(password).sendKeys(pass);
    }
    public void ClickLgnBtn(){
        driver.findElement(LoginBtn).click();
    }
    public String GetErrMsg(){
        return driver.findElement(ErrMsg).getText();
    }
    public void LoginUser(String user,String pass){
        this.SaisieUser(user);
        this.SaisiePass(pass);
        this.ClickLgnBtn();
    }
}
