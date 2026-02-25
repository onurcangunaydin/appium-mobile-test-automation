package com.akakce.mobile.stepdefinitions;

import com.akakce.mobile.context.TestContext;
import com.akakce.mobile.pages.FilterPage;
import com.akakce.mobile.pages.SearchResultPage;
import io.cucumber.java.en.When;

public class FilterStepDefinitions {

    private final SearchResultPage searchResultPage;
    private final FilterPage filterPage;

    public FilterStepDefinitions(TestContext testContext) {
        this.searchResultPage = new SearchResultPage(testContext);
        this.filterPage = new FilterPage(testContext);
    }

    @When("the Filter button is clicked")
    public void clickFilterButton() {
        searchResultPage.tapFilterButton();
    }

    @When("the 4K option is selected")
    public void select4K() {
        filterPage.select4KOption();
    }

    @When("the Show Products button is clicked")
    public void seeProducts() {
        filterPage.tapShowProductsButton();
    }

    @When("the Highest Price sorting is selected")
    public void selectHighPrice() {
        searchResultPage.tapSortButton();
        searchResultPage.selectHighestPriceSort();
    }
}
