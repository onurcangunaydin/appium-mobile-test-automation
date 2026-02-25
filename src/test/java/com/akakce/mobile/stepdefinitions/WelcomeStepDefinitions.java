package com.akakce.mobile.stepdefinitions;

import com.akakce.mobile.context.TestContext;
import com.akakce.mobile.pages.WelcomePage;
import io.cucumber.java.en.Given;

public class WelcomeStepDefinitions {

    private final TestContext testContext;
    private final WelcomePage welcomePage;

    public WelcomeStepDefinitions(TestContext testContext) {
        this.testContext = testContext;
        this.welcomePage = new WelcomePage(testContext);
    }

    @Given("the application is launched")
    public void theApplicationIsLaunched() {
        // Application is automatically launched when the driver is created
    }

    @Given("the user continues without registering")
    public void theUserContinuesWithoutRegistering() {
        welcomePage.continueWithoutRegister();
    }
}
