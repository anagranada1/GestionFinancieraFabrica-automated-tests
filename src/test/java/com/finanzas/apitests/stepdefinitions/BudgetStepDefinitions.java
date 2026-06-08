package com.finanzas.apitests.stepdefinitions;

import com.finanzas.apitests.questions.ResponseField;
import com.finanzas.apitests.support.SessionKeys;
import com.finanzas.apitests.tasks.CreateBudget;
import com.finanzas.apitests.tasks.DeleteBudget;
import com.finanzas.apitests.tasks.GetBudgetComparison;
import com.finanzas.apitests.tasks.ListBudgets;
import com.finanzas.apitests.tasks.UpdateBudget;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.When;

import java.math.BigDecimal;

import static net.serenitybdd.screenplay.GivenWhenThen.seeThat;
import static net.serenitybdd.screenplay.actors.OnStage.theActorInTheSpotlight;
import static org.hamcrest.Matchers.equalTo;
import static org.hamcrest.Matchers.not;
import static org.hamcrest.Matchers.emptyOrNullString;
import static org.hamcrest.Matchers.notNullValue;

/**
 * Step definitions for the Budget management feature.
 */
public class BudgetStepDefinitions {

    @When("she creates a budget of {bigdecimal} for {int} months for that category")
    public void sheCreatesABudgetForThatCategory(BigDecimal amount, int months) {
        theActorInTheSpotlight().attemptsTo(CreateBudget.of(amount, months));
    }

    @Given("she has created a budget of {bigdecimal} for {int} months for that category")
    public void sheHasCreatedABudgetForThatCategory(BigDecimal amount, int months) {
        theActorInTheSpotlight().attemptsTo(CreateBudget.of(amount, months));
    }

    @When("she lists her budgets")
    public void sheListsHerBudgets() {
        theActorInTheSpotlight().attemptsTo(ListBudgets.all());
    }

    @When("she updates that budget to {bigdecimal} for {int} months")
    public void sheUpdatesThatBudget(BigDecimal amount, int months) {
        theActorInTheSpotlight().attemptsTo(UpdateBudget.to(amount, months));
    }

    @When("she deletes that budget")
    public void sheDeletesThatBudget() {
        theActorInTheSpotlight().attemptsTo(DeleteBudget.theRememberedOne());
    }

    @When("she tries to delete a budget with id {string}")
    public void sheTriesToDeleteABudgetWithId(String id) {
        theActorInTheSpotlight().attemptsTo(DeleteBudget.byId(id));
    }

    @When("she requests the budget comparison")
    public void sheRequestsTheBudgetComparison() {
        theActorInTheSpotlight().attemptsTo(GetBudgetComparison.report());
    }

    @And("the response contains the created budget data")
    public void theResponseContainsTheCreatedBudgetData() {
        String expectedCategory = theActorInTheSpotlight().recall(SessionKeys.CREATED_CATEGORY_NAME);
        theActorInTheSpotlight().should(
                seeThat("the budget id", ResponseField.at("id"), not(emptyOrNullString())),
                seeThat("the budget category name", ResponseField.at("categoryName"), equalTo(expectedCategory)),
                seeThat("the budget amount", ResponseField.objectAt("amount"), notNullValue()));
    }
}
