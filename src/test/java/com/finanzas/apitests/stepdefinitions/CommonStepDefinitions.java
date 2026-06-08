package com.finanzas.apitests.stepdefinitions;

import com.finanzas.apitests.questions.ResponseField;
import com.finanzas.apitests.questions.ResponseList;
import com.finanzas.apitests.questions.ResponseStatusCode;
import io.cucumber.java.en.Then;

import static net.serenitybdd.screenplay.GivenWhenThen.seeThat;
import static net.serenitybdd.screenplay.actors.OnStage.theActorInTheSpotlight;
import static org.hamcrest.Matchers.equalTo;
import static org.hamcrest.Matchers.not;
import static org.hamcrest.Matchers.empty;
import static org.hamcrest.Matchers.notNullValue;

/**
 * Reusable assertion steps shared by every feature.
 */
public class CommonStepDefinitions {

    @Then("the API responds with status code {int}")
    public void theApiRespondsWithStatusCode(int expectedStatus) {
        theActorInTheSpotlight().should(
                seeThat("the response status code", ResponseStatusCode.value(), equalTo(expectedStatus)));
    }

    @Then("the response is a non-empty list")
    public void theResponseIsANonEmptyList() {
        theActorInTheSpotlight().should(
                seeThat("the response list", ResponseList.at("$"), not(empty())));
    }

    @Then("the response body has a non-empty {string} field")
    public void theResponseBodyHasANonEmptyField(String field) {
        theActorInTheSpotlight().should(
                seeThat("the field '" + field + "'", ResponseField.objectAt(field), notNullValue()));
    }
}
