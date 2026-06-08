package com.finanzas.apitests.stepdefinitions;

import com.finanzas.apitests.builders.UserBuilder;
import com.finanzas.apitests.models.Credentials;
import com.finanzas.apitests.tasks.Authenticate;
import com.finanzas.apitests.tasks.Login;
import com.finanzas.apitests.tasks.Register;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.When;
import net.serenitybdd.screenplay.actors.OnStage;

/**
 * Authentication steps: the happy-path Background plus negative attempts
 * (invalid login and invalid registration).
 */
public class AuthenticationStepDefinitions {

    @Given("{word} is authenticated against the finance API")
    public void isAuthenticatedAgainstTheFinanceApi(String actorName) {
        OnStage.theActorCalled(actorName).attemptsTo(Authenticate.asANewUser());
    }

    @When("{word} tries to log in with email {string} and password {string}")
    public void triesToLogInWith(String actorName, String email, String password) {
        OnStage.theActorCalled(actorName)
                .attemptsTo(Login.withCredentials(new Credentials(email, password)));
    }

    @When("{word} tries to register with the invalid password {string}")
    public void triesToRegisterWithTheInvalidPassword(String actorName, String password) {
        OnStage.theActorCalled(actorName).attemptsTo(
                Register.withDetails(UserBuilder.aUser().withPassword(password).buildRegisterRequest()));
    }
}
