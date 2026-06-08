package com.finanzas.apitests.tasks;

import com.finanzas.apitests.builders.CategoryBuilder;
import com.finanzas.apitests.config.Endpoints;
import com.finanzas.apitests.interactions.Put;
import com.finanzas.apitests.models.CategoryRequest;
import com.finanzas.apitests.support.SessionKeys;
import net.serenitybdd.annotations.Step;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Task;

import static net.serenitybdd.screenplay.Tasks.instrumented;

/**
 * Business task: update the remembered category with a new (unique) name based
 * on a label, remembering the new name for later assertions.
 */
public class UpdateCategory implements Task {

    private final String newName;

    public UpdateCategory(String newName) {
        this.newName = newName;
    }

    /** Build a fresh unique name from a base label coming from an Examples table. */
    public static UpdateCategory toNameBasedOn(String base) {
        String name = CategoryBuilder.aCategory().withNameBasedOn(base).build().getName();
        return instrumented(UpdateCategory.class, name);
    }

    @Override
    @Step("{0} updates the category to '{1}'")
    public <T extends Actor> void performAs(T actor) {
        String token = actor.recall(SessionKeys.AUTH_TOKEN);
        String id = actor.recall(SessionKeys.CREATED_CATEGORY_ID);

        CategoryRequest request = new CategoryRequest(newName);
        actor.attemptsTo(Put.to(Endpoints.CATEGORIES + "/" + id, request, token));

        actor.remember(SessionKeys.CREATED_CATEGORY_NAME, request.getName());
    }
}
