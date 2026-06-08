package com.finanzas.apitests.tasks;

import com.finanzas.apitests.builders.TransactionBuilder;
import com.finanzas.apitests.config.Endpoints;
import com.finanzas.apitests.interactions.Post;
import com.finanzas.apitests.models.TransactionRequest;
import com.finanzas.apitests.support.SessionKeys;
import net.serenitybdd.annotations.Step;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Task;

import java.math.BigDecimal;

import static net.serenitybdd.screenplay.Tasks.instrumented;

/**
 * Business task: register a transaction (of a given type and amount). By default
 * it uses the remembered category; an explicit category id can be provided to
 * exercise error cases (e.g. a non-existent category).
 */
public class CreateTransaction implements Task {

    private final String type;
    private final BigDecimal amount;
    private final Long explicitCategoryId;

    public CreateTransaction(String type, BigDecimal amount) {
        this(type, amount, null);
    }

    public CreateTransaction(String type, BigDecimal amount, Long explicitCategoryId) {
        this.type = type;
        this.amount = amount;
        this.explicitCategoryId = explicitCategoryId;
    }

    /** Explicit type and amount against the remembered category. */
    public static CreateTransaction of(String type, BigDecimal amount) {
        return instrumented(CreateTransaction.class, type, amount);
    }

    /** Explicit type, amount and category id (for error scenarios). */
    public static CreateTransaction of(String type, BigDecimal amount, Long categoryId) {
        return instrumented(CreateTransaction.class, type, amount, categoryId);
    }

    /** Random (but valid) type and amount against the remembered category. */
    public static CreateTransaction forRememberedCategory() {
        TransactionRequest random = TransactionBuilder.aTransaction().build();
        return of(random.getType(), random.getAmount());
    }

    @Override
    @Step("{0} registers a {1} transaction of {2}")
    public <T extends Actor> void performAs(T actor) {
        String token = actor.recall(SessionKeys.AUTH_TOKEN);
        Long categoryId = (explicitCategoryId != null)
                ? explicitCategoryId
                : Long.valueOf(actor.recall(SessionKeys.CREATED_CATEGORY_ID));

        TransactionRequest request = TransactionBuilder.aTransaction()
                .withCategoryId(categoryId)
                .withType(type)
                .withAmount(amount)
                .build();

        actor.attemptsTo(Post.to(Endpoints.TRANSACTIONS, request, token));
    }
}
