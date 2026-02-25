package com.akakce.mobile.utils;

import io.appium.java_client.AppiumDriver;
import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.ios.IOSDriver;
import org.openqa.selenium.remote.DesiredCapabilities;

import java.net.MalformedURLException;
import java.net.URL;
import java.util.Map;

public class DriverManager {

    private static final ThreadLocal<AppiumDriver> driverThreadLocal = new ThreadLocal<>();

    public static AppiumDriver createDriver(Platform platform, Map<String, String> params) {
        DesiredCapabilities caps = new DesiredCapabilities();
        String appiumUrl = ConfigReader.get("appium.server.url");

        switch (platform) {
            case ANDROID -> {
                caps.setCapability("platformName", "Android");
                caps.setCapability("appium:deviceName", params.get("deviceName"));
                caps.setCapability("appium:udid", params.get("udid"));
                caps.setCapability("appium:platformVersion", params.get("platformVersion"));
                caps.setCapability("appium:automationName", params.get("automationName"));
                caps.setCapability("appium:appPackage", params.get("appPackage"));
                caps.setCapability("appium:appActivity", params.get("appActivity"));
                if (params.containsKey("appPath")) {
                    caps.setCapability("appium:app", System.getProperty("user.dir") + "/" + params.get("appPath"));
                }
                caps.setCapability("appium:autoGrantPermissions", true);
                caps.setCapability("appium:noReset", false);
                try {
                    AndroidDriver androidDriver = new AndroidDriver(new URL(appiumUrl), caps);
                    driverThreadLocal.set(androidDriver);
                } catch (MalformedURLException e) {
                    throw new RuntimeException("Invalid Appium server URL: " + appiumUrl, e);
                }
            }
            case IOS -> {
                caps.setCapability("platformName", "iOS");
                caps.setCapability("appium:deviceName", params.get("deviceName"));
                caps.setCapability("appium:platformVersion", params.get("platformVersion"));
                caps.setCapability("appium:automationName", params.get("automationName"));
                caps.setCapability("appium:bundleId", params.get("bundleId"));
                if (params.containsKey("appPath")) {
                    caps.setCapability("appium:app", System.getProperty("user.dir") + "/" + params.get("appPath"));
                }
                caps.setCapability("appium:autoAcceptAlerts", true);
                caps.setCapability("appium:noReset", false);
                try {
                    IOSDriver iosDriver = new IOSDriver(new URL(appiumUrl), caps);
                    driverThreadLocal.set(iosDriver);
                } catch (MalformedURLException e) {
                    throw new RuntimeException("Invalid Appium server URL: " + appiumUrl, e);
                }
            }
        }

        return driverThreadLocal.get();
    }

    public static AppiumDriver getDriver() {
        return driverThreadLocal.get();
    }

    public static void quitDriver() {
        AppiumDriver driver = driverThreadLocal.get();
        if (driver != null) {
            driver.quit();
            driverThreadLocal.remove();
        }
    }
}
