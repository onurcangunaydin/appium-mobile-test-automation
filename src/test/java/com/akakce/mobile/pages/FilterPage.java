package com.akakce.mobile.pages;

import com.akakce.mobile.context.TestContext;
import com.akakce.mobile.utils.Platform;
import io.appium.java_client.AppiumBy;
import io.appium.java_client.pagefactory.AndroidFindBy;
import io.appium.java_client.pagefactory.iOSXCUITFindBy;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.remote.RemoteWebElement;

import java.util.List;
import java.util.Map;

public class FilterPage extends BasePage {

    @AndroidFindBy(uiAutomator = "new UiSelector().text(\"4K\")")
    @iOSXCUITFindBy(accessibility = "PLACEHOLDER_4K_OPTION")
    private WebElement fourKCheckbox;

    @AndroidFindBy(id = "apply")
    @iOSXCUITFindBy(accessibility = "PLACEHOLDER_SHOW_PRODUCTS_BTN")
    private WebElement showProductsButton;

    public FilterPage(TestContext testContext) {
        super(testContext);
    }

    public void select4KOption() {
        if (testContext.getPlatform() == Platform.ANDROID) {
            select4KOptionAndroid();
            return;
        }

        By iosLocator = AppiumBy.accessibilityId("4K");
        WebElement element = scrollTo(iosLocator);
        waitForClickable(element).click();
    }

    private void select4KOptionAndroid() {
        By textLocator = AppiumBy.androidUIAutomator("new UiSelector().text(\"4K\")");
        scrollTo(textLocator);

        WebElement target = findFirstDisplayed(
                By.xpath("//*[@text='4K']/ancestor::*[@clickable='true'][1]"),
                By.xpath("//*[@text='4K']/following::*[@checkable='true'][1]"),
                By.xpath("//*[@text='4K']")
        );

        if (target == null) {
            throw new AssertionError("No clickable element found for 4K filter");
        }
        try {
            waitForClickable(target).click();
        } catch (Exception clickError) {
            tapWithGesture(target);
        }
    }

    private WebElement findFirstDisplayed(By... locators) {
        for (By locator : locators) {
            List<WebElement> matches = driver.findElements(locator);
            for (WebElement match : matches) {
                try {
                    if (match.isDisplayed()) {
                        return match;
                    }
                } catch (Exception ignored) {
                }
            }
        }
        return null;
    }

    private void tapWithGesture(WebElement element) {
        if (!(element instanceof RemoteWebElement remoteElement)) {
            throw new RuntimeException("4K element is not a RemoteWebElement");
        }

        String elementId = remoteElement.getId();
        if (elementId == null || elementId.isBlank()) {
            throw new RuntimeException("Could not retrieve elementId for 4K element");
        }

        driver.executeScript("mobile: clickGesture", Map.of("elementId", elementId));
    }

    public void tapShowProductsButton() {
        click(showProductsButton);
    }
}
