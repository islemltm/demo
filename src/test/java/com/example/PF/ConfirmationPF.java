package com.example.PF;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class ConfirmationPF {
    WebDriver driver ;
    
    @FindBy(css="[data-test='complete-header']")
    private WebElement ConfMsg;

    public ConfirmationPF(WebDriver driver){
        this.driver = driver;
        PageFactory.initElements(driver,this);

    }
    public String GetConfMsg(){
        return ConfMsg.getText();
    }

}
