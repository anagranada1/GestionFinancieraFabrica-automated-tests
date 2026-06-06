package com.finanzas.apitests.tasks;

import com.finanzas.apitests.builders.CategoryBuilder;
import com.finanzas.apitests.config.Endpoints;
import com.finanzas.apitests.interactions.Post;
import com.finanzas.apitests.models.CategoryRequest;
import com.finanzas.apitests.support.SessionKeys;
import net.serenitybdd.annotations.Step;
import net.serenitybdd.rest.SerenityRest;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Task;

import static net.serenitybdd.screenplay.Tasks.instrumented;

/**
 * Business task: create a category as the authenticated actor, reusing the
 * remembered JWT. The created id and name are remembered for later steps.
 */
public class CreateCategory implements Task {

    private final CategoryRequest request;

    public CreateCategory(CategoryRequest request) {
        this.request = request;
    }

    public static CreateCategory withDetails(CategoryRequest request) {
        return instrumented(CreateCategory.class, request);
    }

    public static CreateCategory withRandomData() {
        return withDetails(CategoryBuilder.aCategory().build());
    }

    @Override
    @Step("{0} creates a category")
    public <T extends Actor> void performAs(T actor) {
        String token = actor.recall(SessionKeys.AUTH_TOKEN);

        actor.attemptsTo(Post.to(Endpoints.CATEGORIES, request, token));

        actor.remember(SessionKeys.CREATED_CATEGORY_NAME, request.getName());
        actor.remember(SessionKeys.CREATED_CATEGORY_ID,
                SerenityRest.lastResponse().jsonPath().getString("id"));
    }
}
