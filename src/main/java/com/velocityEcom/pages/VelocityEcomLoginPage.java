package com.velocityEcom.pages;

import com.velocityEcom.driverFactory.DriverFactory;
import com.velocityEcom.utils.Utility;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class VelocityEcomLoginPage {
    @FindBy (id="tab-admin")
    private WebElement adminButton;
    @FindBy(id="admin-username")
    private  WebElement userName;
    @FindBy(id="admin-password")
    private  WebElement adminPassword;
    @FindBy(id="btn-admin-signin")
    private  WebElement accessDashboardButton;

    public VelocityEcomLoginPage(WebDriver driver){

        PageFactory.initElements(DriverFactory.getDriver(),this);
    }

    public void clicOnAdminButton(){
       adminButton.click();
        System.out.println("Clicking on admin button");
    }
    public void enterUserName(String username){
        userName.sendKeys(username);
        System.out.println("Enter user name");
    }
    public void enterPassord(String password) {
        adminPassword.sendKeys(password);
        System.out.println("Enter password");

    }
    public void clickOnAccessDashboardButton() {
        Utility.scrollingToElement(accessDashboardButton);
        accessDashboardButton.click();
        System.out.println("Clicking on dashboard button");
    }



}
