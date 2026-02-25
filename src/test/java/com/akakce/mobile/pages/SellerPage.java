package com.akakce.mobile.pages;

import com.akakce.mobile.context.TestContext;
import io.appium.java_client.pagefactory.AndroidFindBy;
import io.appium.java_client.pagefactory.iOSXCUITFindBy;
import org.openqa.selenium.WebElement;

public class SellerPage extends BasePage {

    @AndroidFindBy(accessibility = "Satıcıya Git")
    @iOSXCUITFindBy(accessibility = "PLACEHOLDER_GO_TO_SELLER_BTN")
    private WebElement goToSellerButton;

    public SellerPage(TestContext testContext) {
        super(testContext);
    }

    public String getGoToSellerButtonContentDesc() {
        return waitForElement(goToSellerButton).getAttribute("content-desc");
    }

    public boolean isGoToSellerButtonClickable() {
        return waitForClickable(goToSellerButton).isEnabled();
    }
}
