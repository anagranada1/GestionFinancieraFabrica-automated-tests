package com.finanzas.apitests.stepdefinitions;

import com.finanzas.apitests.tasks.GetComparativeReport;
import com.finanzas.apitests.tasks.GetCurrentMonthReport;
import io.cucumber.java.en.When;

import static net.serenitybdd.screenplay.actors.OnStage.theActorInTheSpotlight;

/**
 * Step definitions for the Spending reports feature.
 */
public class SpendingReportStepDefinitions {

    @When("she requests the current month spending report")
    public void sheRequestsTheCurrentMonthSpendingReport() {
        theActorInTheSpotlight().attemptsTo(GetCurrentMonthReport.now());
    }

    @When("she requests the comparative spending report for the current month")
    public void sheRequestsTheComparativeSpendingReportForTheCurrentMonth() {
        theActorInTheSpotlight().attemptsTo(GetComparativeReport.forCurrentMonthAgainstItself());
    }
}
