package com.akakce.mobile.pages;

import com.akakce.mobile.context.TestContext;
import io.appium.java_client.AppiumBy;
import io.appium.java_client.pagefactory.AndroidFindBy;
import io.appium.java_client.pagefactory.iOSXCUITFindBy;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;

import com.akakce.mobile.utils.ConfigReader;

import java.time.Duration;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;

public class SearchResultPage extends BasePage {

    @AndroidFindBy(id = "filter")
    @iOSXCUITFindBy(accessibility = "PLACEHOLDER_FILTER_BTN")
    private WebElement filterButton;

    @AndroidFindBy(id = "filterSort")
    @iOSXCUITFindBy(accessibility = "PLACEHOLDER_SORT_BTN")
    private WebElement sortButton;

    @AndroidFindBy(uiAutomator = "new UiSelector().resourceId(\"com.akakce.akakce:id/sort_icon\").instance(2)")
    @iOSXCUITFindBy(accessibility = "PLACEHOLDER_HIGHEST_PRICE")
    private WebElement highestPriceOption;


    public SearchResultPage(TestContext testContext) {
        super(testContext);
    }

    public void tapFilterButton() {
        By locator = testContext.getPlatform() == com.akakce.mobile.utils.Platform.ANDROID
                ? By.id("filter")
                : AppiumBy.accessibilityId("PLACEHOLDER_FILTER_BTN");
        scrollTo(locator).click();
    }

    public void tapSortButton() {
        scrollAndClick(sortButton);
    }

    public void selectHighestPriceSort() {
        click(highestPriceOption);
    }


    public void tapProductAtIndex(int index) {
        if (testContext.getPlatform() == com.akakce.mobile.utils.Platform.ANDROID) {
            By cardLocator = By.id("com.akakce.akakce:id/card");
            By nameLocator = By.id("com.akakce.akakce:id/name");
            Set<String> seenProducts = new LinkedHashSet<>();
            String targetName = null;

            driver.manage().timeouts().implicitlyWait(Duration.ZERO);
            try {
                for (int scroll = 0; scroll < 15; scroll++) {
                    List<WebElement> cards = driver.findElements(cardLocator);
                    for (int j = 0; j < cards.size(); j++) {
                        WebElement card = cards.get(j);
                        try {
                            String name = card.findElement(nameLocator).getText();

                            if (targetName != null && name.equals(targetName) && j < cards.size() - 1) {
                                driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(
                                        ConfigReader.getInt("explicit.wait.timeout")));
                                waitForClickable(card).click();
                                return;
                            }

                            if (targetName == null && seenProducts.add(name) && seenProducts.size() == index) {
                                if (j < cards.size() - 1) {
                                    driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(
                                            ConfigReader.getInt("explicit.wait.timeout")));
                                    waitForClickable(card).click();
                                    return;
                                }
                                targetName = name;
                                break;
                            }
                        } catch (Exception e) {
                        }
                    }
                    swipeDown();
                }
            } finally {
                driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(
                        ConfigReader.getInt("explicit.wait.timeout")));
            }
        } else {
            By locator = AppiumBy.accessibilityId("PLACEHOLDER_PRODUCT_ITEM");
            scrollTo(locator).click();
        }
    }

}
