package com.finanzas.apitests.stepdefinitions;

import com.finanzas.apitests.tasks.Authenticate;
import io.cucumber.java.en.Given;
import net.serenitybdd.screenplay.actors.OnStage;

/**
 * Shared authentication steps used as a Background across feature files.
 */
public class AuthenticationStepDefinitions {

    @Given("{word} is authenticated against the finance API")
    public void isAuthenticatedAgainstTheFinanceApi(String actorName) {
        OnStage.theActorCalled(actorName).attemptsTo(Authenticate.asANewUser());
    }
}
