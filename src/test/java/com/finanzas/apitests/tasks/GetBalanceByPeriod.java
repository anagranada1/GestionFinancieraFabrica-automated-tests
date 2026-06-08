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
 * Business task: get the balance between two dates
 * ({@code GET /api/v1/balance?fechaInicio=&fechaFin=}).
 */
public class GetBalanceByPeriod implements Task {

    private final String startDate;
    private final String endDate;

    public GetBalanceByPeriod(String startDate, String endDate) {
        this.startDate = startDate;
        this.endDate = endDate;
    }

    public static GetBalanceByPeriod forCurrentMonth() {
        LocalDate today = LocalDate.now();
        LocalDate firstDay = today.withDayOfMonth(1);
        return instrumented(GetBalanceByPeriod.class, firstDay.toString(), today.toString());
    }

    @Override
    @Step("{0} requests the balance between {1} and {2}")
    public <T extends Actor> void performAs(T actor) {
        String token = actor.recall(SessionKeys.AUTH_TOKEN);
        actor.attemptsTo(Get.from(
                Endpoints.BALANCE + "?fechaInicio=" + startDate + "&fechaFin=" + endDate, token));
    }
}
