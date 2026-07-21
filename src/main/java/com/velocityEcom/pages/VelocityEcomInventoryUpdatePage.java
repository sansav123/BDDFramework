package com.velocityEcom.pages;

import com.velocityEcom.driverFactory.DriverFactory;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class VelocityEcomInventoryUpdatePage {
    @FindBy (xpath="//a[text()='Inventory Update']")
    private WebElement inventoryUpdatePageButton;

    @FindBy(xpath="(//div[@class='stat-value'])[1]")
    private WebElement totalEnteries;

    @FindBy (xpath="(//div[@class='stat-value'])[2]")
    private WebElement openPartialDetail;

    @FindBy(xpath="(//div[@class='stat-value'])[3]")
    private WebElement fullyReceived;

    @FindBy (xpath="(//div[@class='stat-value'])[4]")
    private WebElement unitOrdered;

    @FindBy(xpath="(//div[@class='stat-value'])[5]")
    private WebElement totalStockValue;

    public VelocityEcomInventoryUpdatePage(WebDriver driver){
        PageFactory.initElements(driver,this);
    }
    public void clickOnInventoryUpdate(){

        inventoryUpdatePageButton.click();
        System.out.println("Click on inventory update button");
    }

    public String getTotalEnteries(){
        System.out.println("getting total enteries");
        return totalEnteries.getText();

    }
    public String getOpenPartialDetail(){
        System.out.println("getting open partial detail");
        return openPartialDetail.getText();
    }

    public String getFullyReceived(){
        System.out.println("getting fully received");
        return fullyReceived.getText();

    }

    public String getUnitOrdered(){
        System.out.println("getting unit ordered");
        return unitOrdered.getText();
    }
    public String getTotalStockValue(){
        System.out.println("getting total stock value");
        return totalStockValue.getText();
    }


}
