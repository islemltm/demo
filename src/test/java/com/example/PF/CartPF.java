package com.example.PF;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class CartPF {
    WebDriver driver ;

    @FindBy(id="item_4_title_link")
    private WebElement BackpackBtn;

    @FindBy(id="item_0_title_link")
    private WebElement BikeLightBtn;

    @FindBy(id="remove-sauce-labs-backpack")
    private WebElement RmvBackPackBtn;

    @FindBy(id="remove-sauce-labs-bike-light")
    private WebElement RmvBikeLightBtn;

    @FindBy(id="continue-shopping")
    private WebElement ContinueShopBtn;
    
    @FindBy(id="checkout")
    private WebElement CheckOutBtn;


    public CartPF(WebDriver driver){
        this.driver = driver;
        PageFactory.initElements(driver,this);
    }
    public void RmvBackpack(){
        RmvBackPackBtn.click();
    }
    public void RmvBikeLight(){
        RmvBikeLightBtn.click();
    }
    public void ClickContinueShop(){
        ContinueShopBtn.click();
    }
    public void ClickCheckOut(){
        CheckOutBtn.click();
    }
    public boolean CheckBackVisible(){
        return BackpackBtn.isDisplayed();
    }
    public boolean CheckBLiteVisible(){
        return BikeLightBtn.isDisplayed();
    }
    
}
