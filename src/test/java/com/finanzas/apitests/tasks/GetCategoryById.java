package com.finanzas.apitests.tasks;

import com.finanzas.apitests.config.Endpoints;
import com.finanzas.apitests.interactions.Get;
import com.finanzas.apitests.support.SessionKeys;
import net.serenitybdd.annotations.Step;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Task;

import static net.serenitybdd.screenplay.Tasks.instrumented;

/**
 * Business task: fetch a single category by its id, reusing the JWT.
 * When created with {@link #theRememberedOne()} it uses the id remembered
 * after a previous creation.
 */
public class GetCategoryById implements Task {

    private final String id;

    public GetCategoryById(String id) {
        this.id = id;
    }

    public static GetCategoryById withId(String id) {
        return instrumented(GetCategoryById.class, id);
    }

    public static GetCategoryById theRememberedOne() {
        return instrumented(GetCategoryById.class, (String) null);
    }

    @Override
    @Step("{0} fetches the category by id")
    public <T extends Actor> void performAs(T actor) {
        String token = actor.recall(SessionKeys.AUTH_TOKEN);
        String categoryId = (id != null) ? id : actor.recall(SessionKeys.CREATED_CATEGORY_ID);

        actor.attemptsTo(Get.from(Endpoints.CATEGORIES + "/" + categoryId, token));
    }
}
