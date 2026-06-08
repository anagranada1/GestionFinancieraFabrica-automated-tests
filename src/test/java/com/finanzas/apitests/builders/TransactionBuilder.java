package com.finanzas.apitests.builders;

import com.finanzas.apitests.models.TransactionRequest;
import net.datafaker.Faker;

import java.math.BigDecimal;
import java.time.LocalDate;

/**
 * Data builder producing dynamic, valid transaction data for each run.
 * The category id must be provided (a real, owned category).
 */
public class TransactionBuilder {

    private static final Faker FAKER = new Faker();
    private static final String[] TYPES = {"INGRESO", "GASTO"};

    private String type;
    private BigDecimal amount;
    private Long categoryId;
    private String date;

    private TransactionBuilder() {
        this.type = TYPES[FAKER.number().numberBetween(0, TYPES.length)];
        this.amount = BigDecimal.valueOf(FAKER.number().numberBetween(1_000, 500_000));
        this.date = LocalDate.now().minusDays(FAKER.number().numberBetween(0, 28)).toString();
    }

    public static TransactionBuilder aTransaction() {
        return new TransactionBuilder();
    }

    public TransactionBuilder withType(String type) {
        this.type = type;
        return this;
    }

    public TransactionBuilder withAmount(BigDecimal amount) {
        this.amount = amount;
        return this;
    }

    public TransactionBuilder withCategoryId(Long categoryId) {
        this.categoryId = categoryId;
        return this;
    }

    public TransactionBuilder withDate(String date) {
        this.date = date;
        return this;
    }

    public TransactionRequest build() {
        return new TransactionRequest(type, amount, categoryId, date);
    }
}
