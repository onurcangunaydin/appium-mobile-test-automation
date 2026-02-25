package com.akakce.mobile.context;

import com.akakce.mobile.utils.Platform;
import io.appium.java_client.AppiumDriver;

public class TestContext {

    private AppiumDriver driver;
    private Platform platform;

    public AppiumDriver getDriver() {
        return driver;
    }

    public void setDriver(AppiumDriver driver) {
        this.driver = driver;
    }

    public Platform getPlatform() {
        return platform;
    }

    public void setPlatform(Platform platform) {
        this.platform = platform;
    }
}
