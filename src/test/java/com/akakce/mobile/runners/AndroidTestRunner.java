package com.akakce.mobile.runners;

import com.akakce.mobile.utils.TestParameterStore;
import io.cucumber.testng.AbstractTestNGCucumberTests;
import io.cucumber.testng.CucumberOptions;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Parameters;

import java.util.HashMap;
import java.util.Map;

@CucumberOptions(
        features = "src/test/resources/features",
        glue = "com.akakce.mobile.stepdefinitions",
        plugin = {
                "pretty",
                "html:target/cucumber-reports/android-report.html",
                "json:target/cucumber-reports/android-report.json"
        }
)
public class AndroidTestRunner extends AbstractTestNGCucumberTests {

    @Parameters({
            "platform", "deviceName", "udid", "platformVersion",
            "appPackage", "appActivity", "automationName"
    })
    @BeforeClass(alwaysRun = true)
    public void setUpClass(String platform, String deviceName, String udid, String platformVersion,
                           String appPackage, String appActivity,
                           String automationName) {
        Map<String, String> params = new HashMap<>();
        params.put("platform", platform);
        params.put("deviceName", deviceName);
        params.put("udid", udid);
        params.put("platformVersion", platformVersion);
        params.put("appPackage", appPackage);
        params.put("appActivity", appActivity);
        params.put("automationName", automationName);
        TestParameterStore.setParams(params);
    }

    @Override
    @DataProvider(parallel = true)
    public Object[][] scenarios() {
        return super.scenarios();
    }
}
