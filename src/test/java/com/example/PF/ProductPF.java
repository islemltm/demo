package com.example.PF;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
public class ProductPF {
    WebDriver driver ;
    @FindBy(id="add-to-cart-sauce-labs-backpack")
    private WebElement AddBackPackBtn;

    @FindBy(id="remove-sauce-labs-backpack")
    private WebElement RemoveBackPackBtn;

    @FindBy(id="add-to-cart-sauce-labs-bike-light")
    private WebElement AddBikeLightBtn;

    @FindBy(id="remove-sauce-labs-bike-light")
    private WebElement RmvBikeLightBtn;

    @FindBy(css="[data-test='shopping-cart-badge']")
    private WebElement NbrPruduct;

    @FindBy(css="[data-test='shopping-cart-link']")
    private WebElement CartIcon;


    public ProductPF(WebDriver driver){
        this.driver = driver;
        PageFactory.initElements(driver,this);
    }
    public void AddBackPack(){
        AddBackPackBtn.click();
    }
    public void AddBikeLight(){
        AddBikeLightBtn.click();
    }
    public void ClickCartBtn(){
        CartIcon.click();
    }
    public String GetNbrProd(){
        return NbrPruduct.getText();
    }
    public void RemoveBackPack(){
        RemoveBackPackBtn.click();
    }
    public void RemoveBikeLight(){
        RmvBikeLightBtn.click();
    }
    public boolean CheckRmvBackPckVisible(){
        return RemoveBackPackBtn.isDisplayed();
    }
    public boolean CheckRmvBikeLightVisible(){
        return RmvBikeLightBtn.isDisplayed();
    }
}
