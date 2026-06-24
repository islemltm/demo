package com.example.PF;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class LoginPF { 
    WebDriver driver ;
    // définir les locators au niveau du page factory
    @FindBy(id="user-name")
    private WebElement Username ;

    @FindBy(id="password")
    private WebElement Password;
    
    @FindBy(id="login-button")
    private WebElement LoginBtn;

    @FindBy(css="[data-test='error']")
    private WebElement ErrMsg;

    public LoginPF(WebDriver driver){
        this.driver = driver;
        PageFactory.initElements(driver,this);
    }

    // définir les méthoodes 

    public void SaisieUsername(String user){
        Username.sendKeys(user);
    }
    public void SaisiePass(String pass){
        Password.sendKeys(pass);
    }
    public void ClickLgnBtn(){
        LoginBtn.click();
    }
    public String GetErrMsg(){
        return ErrMsg.getText();
    }

    public void LoginUser(String User,String Pass){
        this.SaisieUsername(User);
        this.SaisiePass(Pass);
        this.ClickLgnBtn();
    }
}
