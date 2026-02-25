package com.akakce.mobile.runners;

import io.cucumber.testng.AbstractTestNGCucumberTests;
import io.cucumber.testng.CucumberOptions;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Parameters;

@CucumberOptions(
        features = "src/test/resources/features",
        glue = "com.akakce.mobile.stepdefinitions",
        plugin = {
                "pretty",
                "html:target/cucumber-reports/ios-report.html",
                "json:target/cucumber-reports/ios-report.json"
        }
)
public class IOSTestRunner extends AbstractTestNGCucumberTests {

    @Parameters({
            "platform", "deviceName", "platformVersion",
            "bundleId", "automationName", "appPath"
    })
    @BeforeClass(alwaysRun = true)
    public void setUpClass(String platform, String deviceName, String platformVersion,
                           String bundleId, String automationName, String appPath) {
        System.setProperty("platform", platform);
        System.setProperty("deviceName", deviceName);
        System.setProperty("platformVersion", platformVersion);
        System.setProperty("bundleId", bundleId);
        System.setProperty("automationName", automationName);
        System.setProperty("appPath", appPath);
    }

    @Override
    @DataProvider(parallel = false)
    public Object[][] scenarios() {
        return super.scenarios();
    }
}
