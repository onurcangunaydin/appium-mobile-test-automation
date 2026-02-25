package com.akakce.mobile.stepdefinitions;

import com.akakce.mobile.context.TestContext;
import com.akakce.mobile.pages.HomePage;
import io.cucumber.java.en.When;

public class SearchStepDefinitions {

    private final HomePage homePage;

    public SearchStepDefinitions(TestContext testContext) {
        this.homePage = new HomePage(testContext);
    }

    @When("{string} is typed into the search box")
    public void typedIntoTheSearchBox(String searchQuery) {
        homePage.tapSearchBox();
        homePage.typeSearchQuery(searchQuery);
    }

    @When("the search is performed")
    public void theSearchIsPerformed() {
        homePage.tapSearchButton();
    }
}
