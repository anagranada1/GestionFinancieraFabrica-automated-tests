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
 * Business task: get the comparative spending report between two months
 * ({@code GET /api/v1/reportes/comparative?initialYear=&initialMonth=&finalYear=&finalMonth=}).
 */
public class GetComparativeReport implements Task {

    private final int initialYear;
    private final int initialMonth;
    private final int finalYear;
    private final int finalMonth;

    public GetComparativeReport(int initialYear, int initialMonth, int finalYear, int finalMonth) {
        this.initialYear = initialYear;
        this.initialMonth = initialMonth;
        this.finalYear = finalYear;
        this.finalMonth = finalMonth;
    }

    public static GetComparativeReport forCurrentMonthAgainstItself() {
        LocalDate now = LocalDate.now();
        return instrumented(GetComparativeReport.class,
                now.getYear(), now.getMonthValue(), now.getYear(), now.getMonthValue());
    }

    @Override
    @Step("{0} requests the comparative spending report")
    public <T extends Actor> void performAs(T actor) {
        String token = actor.recall(SessionKeys.AUTH_TOKEN);
        String query = String.format(
                "?initialYear=%d&initialMonth=%d&finalYear=%d&finalMonth=%d",
                initialYear, initialMonth, finalYear, finalMonth);
        actor.attemptsTo(Get.from(Endpoints.SPENDING_REPORT + "/comparative" + query, token));
    }
}
