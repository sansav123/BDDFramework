package com.velocityEcom.pages;

import com.velocityEcom.driverFactory.DriverFactory;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class VelocityEcomDashboardPage {
    @FindBy(xpath = "//div[@class='admin-stat-card success']")
    private WebElement totalProduct;
    @FindBy(xpath = "//div[@class='admin-stat-card']")
    private WebElement totalOrder;
    @FindBy(xpath = "//div[@class='admin-stat-card warning']")
    private WebElement lowStockIteam;
    @FindBy(xpath = "//div[@class='admin-stat-card danger']")
    private WebElement pendingApproval;
    @FindBy(xpath = "(//div[@class='admin-stat-card'])[2]")
    private WebElement totalRevenue;

    public VelocityEcomDashboardPage(WebDriver driver) {
        PageFactory.initElements(DriverFactory.getDriver(), this);
    }

    public String getTotalProduct() {
        totalProduct.getText();
        return totalProduct.getText();

    }

    public String getTotalorder() {
        totalOrder.getText();
        return totalOrder.getText();

    }

    public String getLowStockIteam() {
        return lowStockIteam.getText();


    }

    public String getPendingApproval() {
        return pendingApproval.getText();

    }

    public String getTotalRevanue() {
        return totalRevenue.getText();


    }

}
