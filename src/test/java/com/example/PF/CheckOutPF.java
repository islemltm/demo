package com.example.PF;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class CheckOutPF {
    WebDriver driver ;

    @FindBy(id="first-name")
    private WebElement FirstName;

    @FindBy(id="last-name")
    private WebElement LastName;

    @FindBy(id="postal-code")
    private WebElement CodePostal;

    @FindBy(id="continue")
    private WebElement ContinueBtn;
    
    public CheckOutPF(WebDriver driver){
        this.driver = driver ;
        PageFactory.initElements(driver,this);
    }

    public void SaisieFirstName(String FstName){
        FirstName.sendKeys(FstName);
    }
    public void SaisieLastName(String LstName){
        LastName.sendKeys(LstName);
    }
    public void SaisieZipCode(String Zip){
        CodePostal.sendKeys(Zip);
    }
    public void ClickContinueBtn(){
        ContinueBtn.click();
    }
}
