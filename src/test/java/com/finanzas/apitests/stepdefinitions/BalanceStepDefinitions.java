package com.finanzas.apitests.stepdefinitions;

import com.finanzas.apitests.tasks.GetBalanceByPeriod;
import com.finanzas.apitests.tasks.GetCurrentMonthBalance;
import io.cucumber.java.en.When;

import static net.serenitybdd.screenplay.actors.OnStage.theActorInTheSpotlight;

/**
 * Step definitions for the Balance queries feature.
 */
public class BalanceStepDefinitions {

    @When("she requests the current month balance")
    public void sheRequestsTheCurrentMonthBalance() {
        theActorInTheSpotlight().attemptsTo(GetCurrentMonthBalance.now());
    }

    @When("she requests the balance for the current month period")
    public void sheRequestsTheBalanceForTheCurrentMonthPeriod() {
        theActorInTheSpotlight().attemptsTo(GetBalanceByPeriod.forCurrentMonth());
    }
}
