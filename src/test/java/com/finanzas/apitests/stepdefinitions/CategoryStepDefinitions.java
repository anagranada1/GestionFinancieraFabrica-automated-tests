package com.finanzas.apitests.stepdefinitions;

import com.finanzas.apitests.questions.ResponseField;
import com.finanzas.apitests.questions.ResponseStatusCode;
import com.finanzas.apitests.support.SessionKeys;
import com.finanzas.apitests.tasks.CreateCategory;
import com.finanzas.apitests.tasks.GetCategoryById;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

import static net.serenitybdd.screenplay.GivenWhenThen.seeThat;
import static net.serenitybdd.screenplay.actors.OnStage.theActorInTheSpotlight;
import static org.hamcrest.Matchers.equalTo;
import static org.hamcrest.Matchers.not;
import static org.hamcrest.Matchers.emptyOrNullString;

/**
 * Step definitions for the Category management feature.
 */
public class CategoryStepDefinitions {

    @When("she creates a new category with random data")
    public void sheCreatesANewCategoryWithRandomData() {
        theActorInTheSpotlight().attemptsTo(CreateCategory.withRandomData());
    }

    @Given("she has created a new category")
    public void sheHasCreatedANewCategory() {
        theActorInTheSpotlight().attemptsTo(CreateCategory.withRandomData());
    }

    @When("she requests that category by its id")
    public void sheRequestsThatCategoryByItsId() {
        theActorInTheSpotlight().attemptsTo(GetCategoryById.theRememberedOne());
    }

    @Then("the API responds with status code {int}")
    public void theApiRespondsWithStatusCode(int expectedStatus) {
        theActorInTheSpotlight().should(
                seeThat("the response status code", ResponseStatusCode.value(), equalTo(expectedStatus)));
    }

    @And("the response contains the created category data")
    public void theResponseContainsTheCreatedCategoryData() {
        String expectedName = theActorInTheSpotlight().recall(SessionKeys.CREATED_CATEGORY_NAME);
        theActorInTheSpotlight().should(
                seeThat("the category id", ResponseField.at("id"), not(emptyOrNullString())),
                seeThat("the category name", ResponseField.at("nombre"), equalTo(expectedName)));
    }

    @And("the returned category matches the created one")
    public void theReturnedCategoryMatchesTheCreatedOne() {
        String expectedId = theActorInTheSpotlight().recall(SessionKeys.CREATED_CATEGORY_ID);
        String expectedName = theActorInTheSpotlight().recall(SessionKeys.CREATED_CATEGORY_NAME);
        theActorInTheSpotlight().should(
                seeThat("the category id", ResponseField.at("id"), equalTo(expectedId)),
                seeThat("the category name", ResponseField.at("nombre"), equalTo(expectedName)));
    }
}
