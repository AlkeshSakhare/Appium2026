package com.appiumdemo.test;

import io.appium.java_client.AppiumDriver;
import io.appium.java_client.android.options.UiAutomator2Options;
import io.appium.java_client.remote.AutomationName;
import org.openqa.selenium.By;
import org.openqa.selenium.Platform;
import org.testng.Assert;
import org.testng.annotations.Test;

import java.net.MalformedURLException;
import java.net.URI;
import java.net.URL;
import java.time.Duration;

public class LaunchCalculatorTest {
    @Test
    void add2NoTest() throws MalformedURLException {
        //dumpsys window displays | grep -i mCurrentFocus
        UiAutomator2Options options = new UiAutomator2Options();
        options.setPlatformName(String.valueOf(Platform.ANDROID));
        options.setAutomationName(AutomationName.ANDROID_UIAUTOMATOR2);
        options.setUdid("10609313AH122954");
        options.setPlatformVersion("13");
        options.setAppPackage("com.transsion.calculator");
        options.setAppActivity("com.transsion.calculator.Calculator");
        options.noReset();

        URL url = URI.create("http://127.0.0.1:4723").toURL();
        AppiumDriver driver = new AppiumDriver(url, options);
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
        System.out.println("Application Launched");

        driver.findElement(By.id("com.transsion.calculator:id/digit_8")).click();
        driver.findElement(By.id("com.transsion.calculator:id/op_add")).click();
        driver.findElement(By.id("com.transsion.calculator:id/digit_2")).click();
        driver.findElement(By.id("com.transsion.calculator:id/eq")).click();
        String result = driver.findElement(By.id("com.transsion.calculator:id/result")).getDomAttribute("text");
        System.out.println("result: " + result);
        Assert.assertEquals(result, "10");
        driver.quit();
    }
}
