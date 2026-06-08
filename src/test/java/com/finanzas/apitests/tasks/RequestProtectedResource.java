package com.finanzas.apitests.tasks;

import com.finanzas.apitests.interactions.Get;
import net.serenitybdd.annotations.Step;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Task;

import static net.serenitybdd.screenplay.Tasks.instrumented;

/**
 * Business task: request a protected resource WITHOUT an authentication token,
 * to verify that the API rejects anonymous access.
 */
public class RequestProtectedResource implements Task {

    private final String path;

    public RequestProtectedResource(String path) {
        this.path = path;
    }

    public static RequestProtectedResource at(String path) {
        return instrumented(RequestProtectedResource.class, path);
    }

    @Override
    @Step("{0} requests {1} without authentication")
    public <T extends Actor> void performAs(T actor) {
        actor.attemptsTo(Get.from(path));
    }
}
