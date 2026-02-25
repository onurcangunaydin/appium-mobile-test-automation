package com.akakce.mobile.pages;

import com.akakce.mobile.context.TestContext;
import com.akakce.mobile.utils.ConfigReader;
import com.akakce.mobile.utils.Platform;
import io.appium.java_client.AppiumDriver;
import io.appium.java_client.pagefactory.AppiumFieldDecorator;
import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.util.List;
import java.util.Map;

public abstract class BasePage {

    protected final AppiumDriver driver;
    protected final TestContext testContext;
    protected final WebDriverWait wait;

    public BasePage(TestContext testContext) {
        this.testContext = testContext;
        this.driver = testContext.getDriver();
        int timeout = ConfigReader.getInt("explicit.wait.timeout");
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(timeout));
        PageFactory.initElements(new AppiumFieldDecorator(driver, Duration.ofSeconds(timeout)), this);
    }

    protected WebElement waitForElement(WebElement element) {
        return wait.until(ExpectedConditions.visibilityOf(element));
    }

    protected WebElement waitForClickable(WebElement element) {
        return wait.until(ExpectedConditions.elementToBeClickable(element));
    }

    protected List<WebElement> waitForElements(By locator) {
        wait.until(ExpectedConditions.visibilityOfElementLocated(locator));
        return driver.findElements(locator);
    }

    protected void click(WebElement element) {
        waitForClickable(element).click();
    }

    protected void sendKeys(WebElement element, String text) {
        waitForElement(element);
        element.clear();
        element.sendKeys(text);
    }

    protected String getText(WebElement element) {
        return waitForElement(element).getText();
    }

    protected boolean isDisplayed(WebElement element) {
        return waitForElement(element).isDisplayed();
    }

    protected void pressSearchKey() {
        if (testContext.getPlatform() == Platform.ANDROID) {
            driver.executeScript("mobile: performEditorAction", Map.of("action", "search"));
        } else {
            driver.switchTo().activeElement().sendKeys(Keys.RETURN);
        }
    }

    protected WebElement scrollTo(By locator) {
        int maxScrolls = 10;
        driver.manage().timeouts().implicitlyWait(Duration.ZERO);
        try {
            for (int i = 0; i < maxScrolls; i++) {
                List<WebElement> found = driver.findElements(locator);
                if (!found.isEmpty() && found.get(0).isDisplayed()) {
                    return found.get(0);
                }
                swipeDown();
            }
        } finally {
            driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(
                    ConfigReader.getInt("explicit.wait.timeout")));
        }
        return driver.findElement(locator);
    }


    protected void scrollAndClick(WebElement element) {
        int maxScrolls = 10;
        int timeout = ConfigReader.getInt("explicit.wait.timeout");
        PageFactory.initElements(new AppiumFieldDecorator(driver, Duration.ofSeconds(1)), this);
        try {
            for (int i = 0; i < maxScrolls; i++) {
                try {
                    if (element.isDisplayed()) {
                        PageFactory.initElements(new AppiumFieldDecorator(driver, Duration.ofSeconds(timeout)), this);
                        waitForClickable(element).click();
                        return;
                    }
                } catch (Exception e) {

                }
                swipeDown();
            }
        } finally {

            PageFactory.initElements(new AppiumFieldDecorator(driver, Duration.ofSeconds(timeout)), this);
        }
        waitForClickable(element).click();
    }

    protected void swipeDown() {
        if (testContext.getPlatform() == Platform.ANDROID) {
            driver.executeScript("mobile: scrollGesture", Map.of(
                    "left", 100, "top", 300, "width", 800, "height", 1200,
                    "direction", "down", "percent", 0.75
            ));
        } else {
            driver.executeScript("mobile: scroll", Map.of("direction", "down"));
        }
    }
}
