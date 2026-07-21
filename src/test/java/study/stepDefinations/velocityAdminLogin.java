package study.stepDefinations;

import io.cucumber.java.PendingException;
import io.cucumber.java.en.*;
import org.testng.Reporter;

public class velocityAdminLogin {
    @Given("user is on login page")
    public void user_is_on_login_page() {
        Reporter.log("user is on login page",true);
    }

    @When("user click on Admin button")
    public void user_click_on_admin_button() {
        Reporter.log("user click on Admin button",true);
    }

    @When("user enter userid {string}")
    public void user_enter_userid(String username) {
        Reporter.log("user enter userid",true);

    }

    @When("user enter password {string}")
    public void user_enter_password(String password) {
        Reporter.log("user enter password",true);

    }

    @When("user click on Access Dashboard")
    public void user_click_on_access_dashboard() {
        Reporter.log("user click on Access Dashboard",true);
    }

    @Then("user navigate to Dashboard page")
    public void user_navigate_to_dashboard_page() {
        Reporter.log("user navigate to Dashboard page",true);

    }

    @Then("user can access the product list")
    public void userCanAccessTheProductList() {
        Reporter.log("user can access the product list", true);
    }
}
