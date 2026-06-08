package com.finanzas.apitests.stepdefinitions;

import com.finanzas.apitests.tasks.GetRecommendations;
import io.cucumber.java.en.When;

import static net.serenitybdd.screenplay.actors.OnStage.theActorInTheSpotlight;

/**
 * Step definitions for the Financial recommendations feature.
 */
public class RecommendationStepDefinitions {

    @When("she requests her financial recommendations")
    public void sheRequestsHerFinancialRecommendations() {
        theActorInTheSpotlight().attemptsTo(GetRecommendations.forTheUser());
    }
}
