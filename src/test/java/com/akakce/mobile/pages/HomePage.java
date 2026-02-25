package com.akakce.mobile.pages;

import com.akakce.mobile.context.TestContext;
import io.appium.java_client.pagefactory.AndroidFindBy;
import io.appium.java_client.pagefactory.iOSXCUITFindBy;
import org.openqa.selenium.WebElement;

public class HomePage extends BasePage {

    @AndroidFindBy(id = "searchTextView")
    @iOSXCUITFindBy(accessibility = "PLACEHOLDER_SEARCH_BOX")
    private WebElement searchBox;

    @AndroidFindBy(id = "com.akakce.akakce:id/PLACEHOLDER_SEARCH_BTN")
    @iOSXCUITFindBy(accessibility = "PLACEHOLDER_SEARCH_BTN")
    private WebElement searchButton;

    public HomePage(TestContext testContext) {
        super(testContext);
    }

    public void tapSearchBox() {
        click(searchBox);
    }

    public void typeSearchQuery(String query) {
        sendKeys(searchBox, query);
        pressSearchKey();
    }

    public void tapSearchButton() {
        click(searchButton);
    }
}
