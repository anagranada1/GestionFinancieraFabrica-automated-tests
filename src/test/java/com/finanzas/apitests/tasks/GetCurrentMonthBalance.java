package com.finanzas.apitests.tasks;

import com.finanzas.apitests.config.Endpoints;
import com.finanzas.apitests.interactions.Get;
import com.finanzas.apitests.support.SessionKeys;
import net.serenitybdd.annotations.Step;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Task;

import static net.serenitybdd.screenplay.Tasks.instrumented;

/**
 * Business task: get the current month balance
 * ({@code GET /api/v1/balance/mes-actual}).
 */
public class GetCurrentMonthBalance implements Task {

    public static GetCurrentMonthBalance now() {
        return instrumented(GetCurrentMonthBalance.class);
    }

    @Override
    @Step("{0} requests the current month balance")
    public <T extends Actor> void performAs(T actor) {
        String token = actor.recall(SessionKeys.AUTH_TOKEN);
        actor.attemptsTo(Get.from(Endpoints.BALANCE + "/mes-actual", token));
    }
}
