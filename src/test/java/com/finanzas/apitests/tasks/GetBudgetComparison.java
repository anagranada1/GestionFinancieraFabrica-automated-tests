package com.finanzas.apitests.tasks;

import com.finanzas.apitests.config.Endpoints;
import com.finanzas.apitests.interactions.Get;
import com.finanzas.apitests.support.SessionKeys;
import net.serenitybdd.annotations.Step;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Task;

import static net.serenitybdd.screenplay.Tasks.instrumented;

/**
 * Business task: fetch the budget vs. spending comparison
 * ({@code GET /api/v1/presupuestos/comparativa}).
 */
public class GetBudgetComparison implements Task {

    public static GetBudgetComparison report() {
        return instrumented(GetBudgetComparison.class);
    }

    @Override
    @Step("{0} requests the budget comparison")
    public <T extends Actor> void performAs(T actor) {
        String token = actor.recall(SessionKeys.AUTH_TOKEN);
        actor.attemptsTo(Get.from(Endpoints.BUDGETS + "/comparativa", token));
    }
}
