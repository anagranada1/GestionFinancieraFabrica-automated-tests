package com.finanzas.apitests.tasks;

import com.finanzas.apitests.builders.BudgetBuilder;
import com.finanzas.apitests.config.Endpoints;
import com.finanzas.apitests.interactions.Put;
import com.finanzas.apitests.models.BudgetRequest;
import com.finanzas.apitests.support.SessionKeys;
import net.serenitybdd.annotations.Step;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Task;

import java.math.BigDecimal;

import static net.serenitybdd.screenplay.Tasks.instrumented;

/**
 * Business task: update the remembered budget with a given amount and duration,
 * reusing the remembered category.
 */
public class UpdateBudget implements Task {

    private final BigDecimal amount;
    private final Integer durationMonths;

    public UpdateBudget(BigDecimal amount, Integer durationMonths) {
        this.amount = amount;
        this.durationMonths = durationMonths;
    }

    /** Explicit amount and duration, typically taken from an Examples table. */
    public static UpdateBudget to(BigDecimal amount, Integer durationMonths) {
        return instrumented(UpdateBudget.class, amount, durationMonths);
    }

    /** Random (but valid) amount and duration. */
    public static UpdateBudget theRememberedOne() {
        BudgetRequest random = BudgetBuilder.aBudget().build();
        return to(random.getAmount(), random.getDurationMonths());
    }

    @Override
    @Step("{0} updates the budget to {1} for {2} months")
    public <T extends Actor> void performAs(T actor) {
        String token = actor.recall(SessionKeys.AUTH_TOKEN);
        String budgetId = actor.recall(SessionKeys.CREATED_BUDGET_ID);
        Long categoryId = Long.valueOf(actor.recall(SessionKeys.CREATED_CATEGORY_ID));

        BudgetRequest request = BudgetBuilder.aBudget()
                .withCategoryId(categoryId)
                .withAmount(amount)
                .withDurationMonths(durationMonths)
                .build();

        actor.attemptsTo(Put.to(Endpoints.BUDGETS + "/" + budgetId, request, token));
    }
}
