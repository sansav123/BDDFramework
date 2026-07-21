package study.runner;

import io.cucumber.testng.AbstractTestNGCucumberTests;
import io.cucumber.testng.CucumberOptions;

@CucumberOptions(
        features = "src/test/resources/feature/velocityAdminLogin.feature",
        glue = "study/stepDefinations",
        publish = true,
        //monochrome = true,
        plugin = {"pretty"}
)
public class VelocityEcomRunner extends AbstractTestNGCucumberTests {

}