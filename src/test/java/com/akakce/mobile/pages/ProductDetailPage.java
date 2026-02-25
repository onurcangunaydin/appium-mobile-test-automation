package com.akakce.mobile.pages;

import com.akakce.mobile.context.TestContext;
import io.appium.java_client.pagefactory.AndroidFindBy;
import io.appium.java_client.pagefactory.iOSXCUITFindBy;
import org.openqa.selenium.WebElement;

public class ProductDetailPage extends BasePage {

    @AndroidFindBy(id = "detailBtnLayout")
    @iOSXCUITFindBy(accessibility = "PLACEHOLDER_GO_TO_PRODUCT_BTN")
    private WebElement goToProductButton;

    @AndroidFindBy(id = "com.akakce.akakce:id/PLACEHOLDER_PRODUCT_TITLE")
    @iOSXCUITFindBy(accessibility = "PLACEHOLDER_PRODUCT_TITLE")
    private WebElement productTitle;

    @AndroidFindBy(id = "com.akakce.akakce:id/PLACEHOLDER_PRODUCT_PRICE")
    @iOSXCUITFindBy(accessibility = "PLACEHOLDER_PRODUCT_PRICE")
    private WebElement productPrice;

    public ProductDetailPage(TestContext testContext) {
        super(testContext);
    }

    public void tapGoToProduct() {
        click(goToProductButton);
    }

    public String getProductTitle() {
        return getText(productTitle);
    }

    public String getProductPrice() {
        return getText(productPrice);
    }
}
