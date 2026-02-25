package com.akakce.mobile.pages;

import com.akakce.mobile.context.TestContext;
import com.akakce.mobile.utils.Platform;
import io.appium.java_client.AppiumBy;
import io.appium.java_client.pagefactory.AndroidFindBy;
import io.appium.java_client.pagefactory.iOSXCUITFindBy;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;

import java.time.Duration;

public class WelcomePage extends BasePage {

    @AndroidFindBy(id = "com.akakce.akakce:id/PLACEHOLDER_CONTINUE_BTN")
    @iOSXCUITFindBy(accessibility = "PLACEHOLDER_CONTINUE_BTN")
    private WebElement continueWithoutRegisterButton;

    public WelcomePage(TestContext testContext) {
        super(testContext);
    }

    public void continueWithoutRegister() {
        By continueButtonLocator = testContext.getPlatform() == Platform.ANDROID
                ? By.id("com.akakce.akakce:id/PLACEHOLDER_CONTINUE_BTN")
                : AppiumBy.accessibilityId("PLACEHOLDER_CONTINUE_BTN");

        driver.manage().timeouts().implicitlyWait(Duration.ZERO);
        try {
            if (!driver.findElements(continueButtonLocator).isEmpty()) {
                click(continueWithoutRegisterButton);
            }
        } finally {
            driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(
                    com.akakce.mobile.utils.ConfigReader.getInt("explicit.wait.timeout")));
        }
    }
}
