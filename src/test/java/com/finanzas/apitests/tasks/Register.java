package com.finanzas.apitests.tasks;

import com.finanzas.apitests.config.Endpoints;
import com.finanzas.apitests.interactions.Post;
import com.finanzas.apitests.models.RegisterRequest;
import net.serenitybdd.annotations.Step;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Task;

import static net.serenitybdd.screenplay.Tasks.instrumented;

/**
 * Business task: register a new user account.
 */
public class Register implements Task {

    private final RegisterRequest request;

    public Register(RegisterRequest request) {
        this.request = request;
    }

    public static Register withDetails(RegisterRequest request) {
        return instrumented(Register.class, request);
    }

    @Override
    @Step("{0} registers a new user account")
    public <T extends Actor> void performAs(T actor) {
        actor.attemptsTo(Post.to(Endpoints.AUTH_REGISTER, request));
    }
}
