package com.akakce.mobile.stepdefinitions;

import com.akakce.mobile.context.TestContext;
import com.akakce.mobile.utils.DriverManager;
import com.akakce.mobile.utils.Platform;
import com.akakce.mobile.utils.TestParameterStore;
import io.cucumber.java.After;
import io.cucumber.java.Before;
import io.cucumber.java.Scenario;

import java.util.HashMap;
import java.util.Map;

public class Hooks {

    private final TestContext testContext;

    public Hooks(TestContext testContext) {
        this.testContext = testContext;
    }

    @Before
    public void setUp(Scenario scenario) {
        String platformParam = TestParameterStore.get("platform", "ANDROID");
        Platform platform = Platform.valueOf(platformParam.toUpperCase());
        testContext.setPlatform(platform);

        Map<String, String> params = new HashMap<>();
        params.put("deviceName", TestParameterStore.get("deviceName", "Samsung"));
        params.put("udid", TestParameterStore.get("udid", "R5CXB14QYGD"));
        params.put("platformVersion", TestParameterStore.get("platformVersion", "13"));
        params.put("automationName", TestParameterStore.get("automationName", "UiAutomator2"));

        if (platform == Platform.ANDROID) {
            params.put("appPackage", TestParameterStore.get("appPackage", "com.akakce.akakce"));
            params.put("appActivity", TestParameterStore.get("appActivity", "com.akakce.akakce.ui.splash.SplashActivity"));
            String androidAppPath = TestParameterStore.get("appPath");
            if (androidAppPath != null) {
                params.put("appPath", androidAppPath);
            }
        } else {
            params.put("bundleId", TestParameterStore.get("bundleId", "com.akakce.akakce"));
            String iosAppPath = TestParameterStore.get("appPath");
            if (iosAppPath != null) {
                params.put("appPath", iosAppPath);
            }
        }

        testContext.setDriver(DriverManager.createDriver(platform, params));
    }

    @After
    public void tearDown(Scenario scenario) {
        DriverManager.quitDriver();
    }
}
