package com.velocityEcom.utils;

import com.velocityEcom.driverFactory.DriverFactory;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;

import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.Properties;

public class Utility {

    public static String readDataFromPropertiesFile(String key) throws IOException {
        FileInputStream fileInputStream=new FileInputStream("C:\\Users\\SANDEEP\\IdeaProjects\\24JanBDD\\src\\main\\resources\\config.properties") ;
        Properties properties= new Properties();
        properties.load(fileInputStream);
        String value=properties.getProperty(key);
        System.out.println("Read Data From Properties File"+ key);
        return value;
    }

    public static void scrollingToElement(WebElement element){
        Actions actions=new Actions(DriverFactory.getDriver());
        actions.scrollToElement(element).perform();
        System.out.println("Scrolling To Element");
    }
}
