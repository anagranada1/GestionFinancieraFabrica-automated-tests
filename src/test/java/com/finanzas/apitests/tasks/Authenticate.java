package com.finanzas.apitests.tasks;

import com.finanzas.apitests.builders.UserBuilder;
import net.serenitybdd.annotations.Step;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Task;

import static net.serenitybdd.screenplay.Tasks.instrumented;

/**
 * Business task: obtain a usable session. It registers a fresh, dynamically
 * generated user and then logs in, so downstream tasks can reuse the JWT
 * remembered by {@link Login}. This avoids depending on pre-seeded data.
 */
public class Authenticate implements Task {

    private final UserBuilder user;

    public Authenticate(UserBuilder user) {
        this.user = user;
    }

    /** Authenticate as a brand-new user with random valid data. */
    public static Authenticate asANewUser() {
        return instrumented(Authenticate.class, UserBuilder.aUser());
    }

    /** Authenticate as the user described by the given builder. */
    public static Authenticate as(UserBuilder user) {
        return instrumented(Authenticate.class, user);
    }

    @Override
    @Step("{0} authenticates against the API")
    public <T extends Actor> void performAs(T actor) {
        actor.attemptsTo(
                Register.withDetails(user.buildRegisterRequest()),
                Login.withCredentials(user.credentials()));
    }
}
