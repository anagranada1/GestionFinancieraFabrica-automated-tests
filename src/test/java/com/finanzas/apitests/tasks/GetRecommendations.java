package com.finanzas.apitests.tasks;

import com.finanzas.apitests.config.Endpoints;
import com.finanzas.apitests.interactions.Get;
import com.finanzas.apitests.support.SessionKeys;
import net.serenitybdd.annotations.Step;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Task;

import static net.serenitybdd.screenplay.Tasks.instrumented;

/**
 * Business task: get the user's financial recommendations
 * ({@code GET /api/v1/recomendaciones}).
 */
public class GetRecommendations implements Task {

    public static GetRecommendations forTheUser() {
        return instrumented(GetRecommendations.class);
    }

    @Override
    @Step("{0} requests the financial recommendations")
    public <T extends Actor> void performAs(T actor) {
        String token = actor.recall(SessionKeys.AUTH_TOKEN);
        actor.attemptsTo(Get.from(Endpoints.RECOMMENDATIONS, token));
    }
}
