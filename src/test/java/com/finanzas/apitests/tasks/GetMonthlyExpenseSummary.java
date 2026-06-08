package com.finanzas.apitests.tasks;

import com.finanzas.apitests.config.Endpoints;
import com.finanzas.apitests.interactions.Get;
import com.finanzas.apitests.support.SessionKeys;
import net.serenitybdd.annotations.Step;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Task;

import java.time.LocalDate;

import static net.serenitybdd.screenplay.Tasks.instrumented;

/**
 * Business task: fetch the monthly expense summary grouped by category for a
 * given year and month ({@code GET /api/v1/transacciones/resumen/{anio}/{mes}}).
 */
public class GetMonthlyExpenseSummary implements Task {

    private final int year;
    private final int month;

    public GetMonthlyExpenseSummary(int year, int month) {
        this.year = year;
        this.month = month;
    }

    public static GetMonthlyExpenseSummary forCurrentMonth() {
        LocalDate now = LocalDate.now();
        return instrumented(GetMonthlyExpenseSummary.class, now.getYear(), now.getMonthValue());
    }

    @Override
    @Step("{0} requests the expense summary for {1}/{2}")
    public <T extends Actor> void performAs(T actor) {
        String token = actor.recall(SessionKeys.AUTH_TOKEN);
        actor.attemptsTo(Get.from(
                Endpoints.TRANSACTIONS + "/resumen/" + year + "/" + month, token));
    }
}
