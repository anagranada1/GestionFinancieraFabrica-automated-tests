package com.finanzas.apitests.tasks;

import com.finanzas.apitests.builders.BudgetBuilder;
import com.finanzas.apitests.config.Endpoints;
import com.finanzas.apitests.interactions.Post;
import com.finanzas.apitests.models.BudgetRequest;
import com.finanzas.apitests.support.SessionKeys;
import net.serenitybdd.annotations.Step;
import net.serenitybdd.rest.SerenityRest;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Task;

import java.math.BigDecimal;

import static net.serenitybdd.screenplay.Tasks.instrumented;

/**
 * Business task: create a budget (of a given amount and duration) for the
 * remembered category. The created budget id is remembered for later steps.
 */
public class CreateBudget implements Task {

    private final BigDecimal amount;
    private final Integer durationMonths;

    public CreateBudget(BigDecimal amount, Integer durationMonths) {
        this.amount = amount;
        this.durationMonths = durationMonths;
    }

    /** Explicit amount and duration, typically taken from an Examples table. */
    public static CreateBudget of(BigDecimal amount, Integer durationMonths) {
        return instrumented(CreateBudget.class, amount, durationMonths);
    }

    /** Random (but valid) amount and duration. */
    public static CreateBudget forRememberedCategory() {
        BudgetRequest random = BudgetBuilder.aBudget().build();
        return of(random.getAmount(), random.getDurationMonths());
    }

    @Override
    @Step("{0} creates a budget of {1} for {2} months")
    public <T extends Actor> void performAs(T actor) {
        String token = actor.recall(SessionKeys.AUTH_TOKEN);
        Long categoryId = Long.valueOf(actor.recall(SessionKeys.CREATED_CATEGORY_ID));

        BudgetRequest request = BudgetBuilder.aBudget()
                .withCategoryId(categoryId)
                .withAmount(amount)
                .withDurationMonths(durationMonths)
                .build();

        actor.attemptsTo(Post.to(Endpoints.BUDGETS, request, token));

        actor.remember(SessionKeys.CREATED_BUDGET_ID,
                SerenityRest.lastResponse().jsonPath().getString("id"));
    }
}
