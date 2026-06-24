package com.example.PF;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class CheckOut2PF {
    WebDriver driver ;

    @FindBy(id="item_0_title_link")
    private WebElement BikeLightBtn;

    @FindBy(css="[data-test='inventory-item-price']")
    private WebElement BikeLightPrice;

    @FindBy(css="[data-test='finish']")
    private WebElement FinishBtn;


    public CheckOut2PF(WebDriver driver){
        this.driver = driver ;
        PageFactory.initElements(driver,this);
    }

    public boolean CheckBLiteVisible(){
        return BikeLightBtn.isDisplayed();
    }
    public String GetBikeLightPrice(){
        return BikeLightPrice.getText();
    }
    public void ClickFinishBtn(){
        FinishBtn.click();
    }
    
    
}
