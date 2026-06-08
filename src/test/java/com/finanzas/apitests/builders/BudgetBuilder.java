package com.finanzas.apitests.builders;

import com.finanzas.apitests.models.BudgetRequest;
import net.datafaker.Faker;

import java.math.BigDecimal;

/**
 * Data builder producing dynamic, valid budget data for each run.
 * The category id must be provided (a real, owned category).
 */
public class BudgetBuilder {

    private static final Faker FAKER = new Faker();

    private Long categoryId;
    private BigDecimal amount;
    private Integer durationMonths;

    private BudgetBuilder() {
        this.amount = BigDecimal.valueOf(FAKER.number().numberBetween(50_000, 1_000_000));
        this.durationMonths = FAKER.number().numberBetween(0, 12);
    }

    public static BudgetBuilder aBudget() {
        return new BudgetBuilder();
    }

    public BudgetBuilder withCategoryId(Long categoryId) {
        this.categoryId = categoryId;
        return this;
    }

    public BudgetBuilder withAmount(BigDecimal amount) {
        this.amount = amount;
        return this;
    }

    public BudgetBuilder withDurationMonths(Integer durationMonths) {
        this.durationMonths = durationMonths;
        return this;
    }

    public BudgetRequest build() {
        return new BudgetRequest(categoryId, amount, durationMonths);
    }
}
