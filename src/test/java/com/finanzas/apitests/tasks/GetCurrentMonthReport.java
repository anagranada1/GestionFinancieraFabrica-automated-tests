package com.finanzas.apitests.tasks;

import com.finanzas.apitests.config.Endpoints;
import com.finanzas.apitests.interactions.Get;
import com.finanzas.apitests.support.SessionKeys;
import net.serenitybdd.annotations.Step;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Task;

import static net.serenitybdd.screenplay.Tasks.instrumented;

/**
 * Business task: get the current month spending report
 * ({@code GET /api/v1/reportes/current-month}).
 */
public class GetCurrentMonthReport implements Task {

    public static GetCurrentMonthReport now() {
        return instrumented(GetCurrentMonthReport.class);
    }

    @Override
    @Step("{0} requests the current month spending report")
    public <T extends Actor> void performAs(T actor) {
        String token = actor.recall(SessionKeys.AUTH_TOKEN);
        actor.attemptsTo(Get.from(Endpoints.SPENDING_REPORT + "/current-month", token));
    }
}
