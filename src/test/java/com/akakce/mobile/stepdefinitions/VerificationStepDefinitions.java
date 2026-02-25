package com.akakce.mobile.stepdefinitions;

import com.akakce.mobile.context.TestContext;
import com.akakce.mobile.pages.SellerPage;
import io.cucumber.java.en.Then;
import org.testng.Assert;

public class VerificationStepDefinitions {

    private final SellerPage sellerPage;

    public VerificationStepDefinitions(TestContext testContext) {
        this.sellerPage = new SellerPage(testContext);
    }

    @Then("the Go to Seller button is displayed")
    public void theGoToSellerButtonIsDisplayed() {
        Assert.assertEquals(sellerPage.getGoToSellerButtonContentDesc(), "Satıcıya Git",
                "Button content-desc does not match expected value");
        Assert.assertTrue(sellerPage.isGoToSellerButtonClickable(),
                "Go to Seller button is not clickable");
    }
}
