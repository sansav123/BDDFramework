package hooks;

import com.velocityEcom.driverFactory.DriverFactory;
import com.velocityEcom.utils.Utility;
import io.cucumber.java.After;
import io.cucumber.java.Before;
import io.cucumber.java.Scenario;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;

import java.io.IOException;

public class Hooks {
    @Before
    public void launchapplication() throws IOException {
        DriverFactory.setBrowser(Utility.readDataFromPropertiesFile("browser"));
    }
    @After(order=1)
    public void tearDown() throws InterruptedException {
        Thread.sleep(8000);
        DriverFactory.getDriver().quit();
        System.out.println("Browser is closed");
    }
    @After(order=2)
    public void takeScreenshot(Scenario scenario) throws InterruptedException {
        if (scenario.isFailed())
         {
             Thread.sleep(5000);
            byte[] file = ((TakesScreenshot) DriverFactory.getDriver()).getScreenshotAs(OutputType.BYTES);
            scenario.attach(file, "image/png", scenario.getName());
        }
    }

}
