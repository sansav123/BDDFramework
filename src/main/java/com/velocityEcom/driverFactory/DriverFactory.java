package com.velocityEcom.driverFactory;

import com.velocityEcom.utils.Utility;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;

import java.io.IOException;
import java.time.Duration;

public class DriverFactory {
  static WebDriver driver;
  public static void setBrowser(String browser) throws IOException {
      if(browser.equals("chrome")){
          driver=new ChromeDriver();
          System.out.println("Chrome driver is open");
      } else if (browser.equals("edge"))
      {
          driver=new EdgeDriver();
          System.out.println("Edge driver is open");
      } else if (browser.equals("firefox")) {
          driver=new FirefoxDriver();
          System.out.println("firefox driver is open");
      }

      System.out.println("Browser is open "+ browser);
      driver.manage().window().maximize();
      driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
      driver.get(Utility.readDataFromPropertiesFile("url"));
  }
  public static WebDriver getDriver(){
      return driver;
    }

}
