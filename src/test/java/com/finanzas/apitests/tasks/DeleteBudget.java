package com.finanzas.apitests.tasks;

import com.finanzas.apitests.config.Endpoints;
import com.finanzas.apitests.interactions.Delete;
import com.finanzas.apitests.support.SessionKeys;
import net.serenitybdd.annotations.Step;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Task;

import static net.serenitybdd.screenplay.Tasks.instrumented;

/**
 * Business task: delete the remembered budget.
 */
public class DeleteBudget implements Task {

    public static DeleteBudget theRememberedOne() {
        return instrumented(DeleteBudget.class);
    }

    @Override
    @Step("{0} deletes the budget")
    public <T extends Actor> void performAs(T actor) {
        String token = actor.recall(SessionKeys.AUTH_TOKEN);
        String budgetId = actor.recall(SessionKeys.CREATED_BUDGET_ID);
        actor.attemptsTo(Delete.from(Endpoints.BUDGETS + "/" + budgetId, token));
    }
}
