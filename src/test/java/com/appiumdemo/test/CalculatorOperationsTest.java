package com.appiumdemo.test;

import io.appium.java_client.AppiumDriver;
import io.appium.java_client.android.options.UiAutomator2Options;
import io.appium.java_client.remote.AutomationName;
import org.openqa.selenium.By;
import org.openqa.selenium.Platform;
import org.openqa.selenium.WebElement;
import org.testng.Assert;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.IOException;
import java.net.URI;
import java.net.URL;
import java.time.Duration;
import java.util.Properties;

public class CalculatorOperationsTest {
    Properties properties;
    String configPath = "/src/test/resources/config.properties";
    AppiumDriver driver;
    UiAutomator2Options options;

    @Test(enabled = false)
    void launchCalculator() {
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
        System.out.println("Application Launched");
    }

    @BeforeClass
    void setUp() {
        try {
            properties = new Properties();
            properties.load(new FileReader(System.getProperty("user.dir") + configPath));
            options = new UiAutomator2Options();
            options.setPlatformName(String.valueOf(Platform.ANDROID));
            options.setAutomationName(AutomationName.ANDROID_UIAUTOMATOR2);
            options.setUdid(properties.getProperty("UDID"));
            options.setPlatformVersion(properties.getProperty("ANDROID_VERSION"));
            options.setAppPackage(properties.getProperty("PACKAGE"));
            options.setAppActivity(properties.getProperty("ACTIVITY"));
            options.noReset();
            URL url = URI.create("http://127.0.0.1:4723").toURL();
            driver = new AppiumDriver(url, options);
        } catch (FileNotFoundException e) {
            throw new RuntimeException(e);
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }


    @AfterClass
    public void quit() {
        driver.quit();
    }

    @Test(priority = 1)
    void add2Nos() {
        WebElement no5 = driver.findElement(By.id("com.android.calculator2:id/digit_5"));
        WebElement no0 = driver.findElement(By.id("com.android.calculator2:id/digit_0"));
        WebElement addBtn = driver.findElement(By.id("com.android.calculator2:id/op_add"));
        WebElement resultDisplay = driver.findElement(By.id("com.android.calculator2:id/result"));
        no5.click();
        no0.click();
        addBtn.click();
        no5.click();
        no0.click();
        String actualResult = resultDisplay.getText();
        driver.findElement(By.id("com.android.calculator2:id/eq")).click();
        System.out.println("actualResult: " + actualResult);
        Assert.assertEquals(actualResult, "100");
    }

    @Test(priority = 2)
    void sub2Nos() {
        WebElement no5 = driver.findElement(By.id("com.android.calculator2:id/digit_5"));
        WebElement no0 = driver.findElement(By.id("com.android.calculator2:id/digit_0"));
        WebElement subBtn = driver.findElement(By.id("com.android.calculator2:id/op_sub"));
        WebElement resultDisplay = driver.findElement(By.id("com.android.calculator2:id/result"));
        no5.click();
        no0.click();
        subBtn.click();
        no5.click();
        no0.click();
        String actualResult = resultDisplay.getText();
        driver.findElement(By.id("com.android.calculator2:id/eq")).click();
        System.out.println("actualResult: " + actualResult);
        Assert.assertEquals(actualResult, "0");
    }

    @Test(priority = 3)
    void mul2Nos() {
        WebElement no5 = driver.findElement(By.id("com.android.calculator2:id/digit_5"));
        WebElement no0 = driver.findElement(By.id("com.android.calculator2:id/digit_0"));
        WebElement mulBtn = driver.findElement(By.id("com.android.calculator2:id/op_mul"));
        WebElement resultDisplay = driver.findElement(By.id("com.android.calculator2:id/result"));
        no5.click();
        no0.click();
        mulBtn.click();
        no5.click();
        no0.click();
        String actualResult = resultDisplay.getText();
        driver.findElement(By.id("com.android.calculator2:id/eq")).click();
        System.out.println("actualResult: " + actualResult);
        Assert.assertEquals(actualResult, "2,500");
    }

    @Test(priority = 4)
    void div2Nos() {
        WebElement no5 = driver.findElement(By.id("com.android.calculator2:id/digit_5"));
        WebElement no0 = driver.findElement(By.id("com.android.calculator2:id/digit_0"));
        WebElement divBtn = driver.findElement(By.id("com.android.calculator2:id/op_div"));
        WebElement resultDisplay = driver.findElement(By.id("com.android.calculator2:id/result"));
        no5.click();
        no0.click();
        divBtn.click();
        no5.click();
        no0.click();
        String actualResult = resultDisplay.getText();
        driver.findElement(By.id("com.android.calculator2:id/eq")).click();
        System.out.println("actualResult: " + actualResult);
        Assert.assertEquals(actualResult, "1");
    }
}
