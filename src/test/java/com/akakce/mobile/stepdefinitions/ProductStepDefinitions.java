package com.akakce.mobile.stepdefinitions;

import com.akakce.mobile.context.TestContext;
import com.akakce.mobile.pages.ProductDetailPage;
import com.akakce.mobile.pages.SearchResultPage;
import io.cucumber.java.en.When;

public class ProductStepDefinitions {

    private final SearchResultPage searchResultPage;
    private final ProductDetailPage productDetailPage;

    public ProductStepDefinitions(TestContext testContext) {
        this.searchResultPage = new SearchResultPage(testContext);
        this.productDetailPage = new ProductDetailPage(testContext);
    }

    @When("the {int}th product is clicked")
    public void theProductIsClicked(int index) {
        searchResultPage.tapProductAtIndex(index);
    }

    @When("the Go to Product button is clicked")
    public void theGoToProductButtonIsClicked() {
        productDetailPage.tapGoToProduct();
    }
}
