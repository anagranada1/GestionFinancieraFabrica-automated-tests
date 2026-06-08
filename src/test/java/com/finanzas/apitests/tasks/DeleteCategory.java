package com.finanzas.apitests.tasks;

import com.finanzas.apitests.config.Endpoints;
import com.finanzas.apitests.interactions.Delete;
import com.finanzas.apitests.support.SessionKeys;
import net.serenitybdd.annotations.Step;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Task;

import static net.serenitybdd.screenplay.Tasks.instrumented;

/**
 * Business task: delete the remembered category.
 */
public class DeleteCategory implements Task {

    public static DeleteCategory theRememberedOne() {
        return instrumented(DeleteCategory.class);
    }

    @Override
    @Step("{0} deletes the category")
    public <T extends Actor> void performAs(T actor) {
        String token = actor.recall(SessionKeys.AUTH_TOKEN);
        String id = actor.recall(SessionKeys.CREATED_CATEGORY_ID);
        actor.attemptsTo(Delete.from(Endpoints.CATEGORIES + "/" + id, token));
    }
}
