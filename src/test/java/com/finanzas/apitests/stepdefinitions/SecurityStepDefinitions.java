package com.finanzas.apitests.stepdefinitions;

import com.finanzas.apitests.tasks.RequestProtectedResource;
import io.cucumber.java.en.When;
import net.serenitybdd.screenplay.actors.OnStage;

/**
 * Step definitions for unauthorized-access (security) scenarios.
 */
public class SecurityStepDefinitions {

    @When("an anonymous user requests the protected resource {string}")
    public void anAnonymousUserRequestsTheProtectedResource(String path) {
        OnStage.theActorCalled("Anonymous").attemptsTo(RequestProtectedResource.at(path));
    }
}
