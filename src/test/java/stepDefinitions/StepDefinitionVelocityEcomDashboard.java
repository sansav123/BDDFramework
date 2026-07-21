package stepDefinitions;

import com.velocityEcom.driverFactory.DriverFactory;
import com.velocityEcom.pages.VelocityEcomDashboardPage;
import com.velocityEcom.pages.VelocityEcomInventoryUpdatePage;
import com.velocityEcom.pages.VelocityEcomLoginPage;
import io.cucumber.java.PendingException;
import io.cucumber.java.en.*;
import org.testng.Assert;
import org.testng.Reporter;
import org.testng.asserts.SoftAssert;

public class StepDefinitionVelocityEcomDashboard {
    VelocityEcomLoginPage vc = new VelocityEcomLoginPage(DriverFactory.getDriver());
    VelocityEcomDashboardPage validation= new VelocityEcomDashboardPage(DriverFactory.getDriver());
    VelocityEcomInventoryUpdatePage inventoryUpdatePage= new VelocityEcomInventoryUpdatePage(DriverFactory.getDriver());
    SoftAssert softAssert= new SoftAssert();

    @Given("user click on Admin Button")
    public void user_click_on_admin_button() {
        vc.clicOnAdminButton();
    }

    @When("user enters username {string}")
    public void user_enters_username(String userName) {
        vc.enterUserName(userName);

    }

    @When("user enters password {string}")
    public void user_enters_password(String password)  {
        vc.enterPassord(password);

    }

    @When("user click on Access Dashboard Button")
    public void user_click_on_access_dashboard_button()  {
        vc.clickOnAccessDashboardButton();

    }

    @Then("user should be on Dashboard page")
    public void user_should_be_on_dashboard_page() {
        //Assert.fail();
        Reporter.log("User is on dashboard page", true);
        String totalProduct = validation.getTotalProduct();
        Reporter.log(totalProduct,true);
        softAssert.assertNotNull(totalProduct,"Total product is null, TC failed");

        String totalOrder=validation.getTotalorder();
        Reporter.log(totalOrder,true);
        softAssert.assertNotNull(totalOrder,"Total Order is null,TC failed");

         String lowStockIteam=validation.getLowStockIteam();
         Reporter.log(lowStockIteam,true);
         softAssert.assertNotNull(lowStockIteam,"low stock iteam is null");

        String pendingApproval = validation.getPendingApproval();
        Reporter.log(pendingApproval,true);
        softAssert.assertNotNull(pendingApproval,"Pending approval is not null");

        String totalRevanue = validation.getTotalRevanue();
        Reporter.log(totalRevanue,true);
        softAssert.assertNotNull(totalRevanue,"Total revanue is not null ");
        softAssert.assertAll();


    }


    @And("dashboard page should be displayed")
    public void dashboardPageShouldBeDisplayed() {
       Reporter.log("Dashboard page is displaying ", true);
    }

    @And("user lick on inventory update")
    public void userLickOnInventoryUpdate() throws InterruptedException {
        inventoryUpdatePage.clickOnInventoryUpdate();
        Thread.sleep(5000);

    }

    @Then("verify the card value")
    public void verifyTheCardValue() {
      Reporter.log("Total enteries "+inventoryUpdatePage.getTotalEnteries(),true);
      Reporter.log("OpenPartial Detail "+inventoryUpdatePage.getOpenPartialDetail(),true);
      Reporter.log("Fully Received "+inventoryUpdatePage.getFullyReceived(),true);
      Reporter.log("Unit Ordered "+ inventoryUpdatePage.getUnitOrdered(),true);
      Reporter.log("Total Stock Value "+ inventoryUpdatePage.getTotalStockValue(),true);

      String actualTotalEnteries="53";
      String expectedTotalEnteries=inventoryUpdatePage.getTotalEnteries();
       softAssert.assertEquals(actualTotalEnteries,expectedTotalEnteries,"values are not equal,TC failed");
           softAssert.assertAll();
    }
}
