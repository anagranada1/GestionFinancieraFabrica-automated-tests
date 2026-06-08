package com.finanzas.apitests.stepdefinitions;

import com.finanzas.apitests.questions.ResponseField;
import com.finanzas.apitests.support.SessionKeys;
import com.finanzas.apitests.tasks.CreateTransaction;
import com.finanzas.apitests.tasks.GetMonthlyExpenseSummary;
import com.finanzas.apitests.tasks.ListTransactions;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.When;

import java.math.BigDecimal;

import static net.serenitybdd.screenplay.GivenWhenThen.seeThat;
import static net.serenitybdd.screenplay.actors.OnStage.theActorInTheSpotlight;
import static org.hamcrest.Matchers.equalTo;
import static org.hamcrest.Matchers.not;
import static org.hamcrest.Matchers.emptyOrNullString;

/**
 * Step definitions for the Transaction management feature.
 */
public class TransactionStepDefinitions {

    @When("she registers a {string} transaction of {bigdecimal} for that category")
    public void sheRegistersATransactionForThatCategory(String type, BigDecimal amount) {
        theActorInTheSpotlight().attemptsTo(CreateTransaction.of(type, amount));
    }

    @Given("she has registered a {string} transaction of {bigdecimal} for that category")
    public void sheHasRegisteredATransactionForThatCategory(String type, BigDecimal amount) {
        theActorInTheSpotlight().attemptsTo(CreateTransaction.of(type, amount));
    }

    @When("she registers a {string} transaction of {bigdecimal} for a non-existent category")
    public void sheRegistersATransactionForANonExistentCategory(String type, BigDecimal amount) {
        theActorInTheSpotlight().attemptsTo(CreateTransaction.of(type, amount, 999_999_999L));
    }

    @When("she lists her transactions")
    public void sheListsHerTransactions() {
        theActorInTheSpotlight().attemptsTo(ListTransactions.all());
    }

    @When("she requests the expense summary for the current month")
    public void sheRequestsTheExpenseSummaryForTheCurrentMonth() {
        theActorInTheSpotlight().attemptsTo(GetMonthlyExpenseSummary.forCurrentMonth());
    }

    @And("the response contains the registered transaction data")
    public void theResponseContainsTheRegisteredTransactionData() {
        String expectedCategory = theActorInTheSpotlight().recall(SessionKeys.CREATED_CATEGORY_NAME);
        theActorInTheSpotlight().should(
                seeThat("the transaction id", ResponseField.at("id"), not(emptyOrNullString())),
                seeThat("the transaction category", ResponseField.at("categoria"), equalTo(expectedCategory)));
    }
}
