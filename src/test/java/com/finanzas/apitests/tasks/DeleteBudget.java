package com.finanzas.apitests.tasks;

import com.finanzas.apitests.config.Endpoints;
import com.finanzas.apitests.interactions.Delete;
import com.finanzas.apitests.support.SessionKeys;
import net.serenitybdd.annotations.Step;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Task;

import static net.serenitybdd.screenplay.Tasks.instrumented;

/**
 * Business task: delete a budget. By default it deletes the remembered budget;
 * an explicit id can be provided to exercise the not-found case.
 */
public class DeleteBudget implements Task {

    private final String explicitId;

    public DeleteBudget() {
        this.explicitId = null;
    }

    public DeleteBudget(String explicitId) {
        this.explicitId = explicitId;
    }

    public static DeleteBudget theRememberedOne() {
        return instrumented(DeleteBudget.class);
    }

    public static DeleteBudget byId(String id) {
        return instrumented(DeleteBudget.class, id);
    }

    @Override
    @Step("{0} deletes the budget")
    public <T extends Actor> void performAs(T actor) {
        String token = actor.recall(SessionKeys.AUTH_TOKEN);
        String budgetId = (explicitId != null) ? explicitId : actor.recall(SessionKeys.CREATED_BUDGET_ID);
        actor.attemptsTo(Delete.from(Endpoints.BUDGETS + "/" + budgetId, token));
    }
}
