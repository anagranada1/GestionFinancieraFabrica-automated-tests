package com.finanzas.apitests.tasks;

import com.finanzas.apitests.config.Endpoints;
import com.finanzas.apitests.interactions.Post;
import com.finanzas.apitests.models.Credentials;
import com.finanzas.apitests.models.LoginRequest;
import com.finanzas.apitests.support.SessionKeys;
import net.serenitybdd.annotations.Step;
import net.serenitybdd.rest.SerenityRest;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Task;

import static net.serenitybdd.screenplay.Tasks.instrumented;

/**
 * Business task: log in with the given credentials and remember the JWT so it
 * can be reused by the remaining (authenticated) requests in the scenario.
 */
public class Login implements Task {

    private final Credentials credentials;

    public Login(Credentials credentials) {
        this.credentials = credentials;
    }

    public static Login withCredentials(Credentials credentials) {
        return instrumented(Login.class, credentials);
    }

    @Override
    @Step("{0} logs in")
    public <T extends Actor> void performAs(T actor) {
        actor.attemptsTo(
                Post.to(Endpoints.AUTH_LOGIN,
                        new LoginRequest(credentials.getEmail(), credentials.getPassword())));

        String token = SerenityRest.lastResponse().jsonPath().getString("token");
        actor.remember(SessionKeys.AUTH_TOKEN, token);
        actor.remember(SessionKeys.CURRENT_CREDENTIALS, credentials);
    }
}
