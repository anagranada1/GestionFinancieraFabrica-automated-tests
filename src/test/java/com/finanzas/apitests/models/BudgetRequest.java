package com.finanzas.apitests.models;

import com.fasterxml.jackson.annotation.JsonProperty;

import java.math.BigDecimal;

/**
 * Request model for {@code POST}/{@code PUT} {@code /api/v1/presupuestos}.
 * {@code durationMonths} is the number of extra months (0..12).
 */
public class BudgetRequest {

    @JsonProperty("categoryId")
    private final Long categoryId;

    @JsonProperty("amount")
    private final BigDecimal amount;

    @JsonProperty("durationMonths")
    private final Integer durationMonths;

    public BudgetRequest(Long categoryId, BigDecimal amount, Integer durationMonths) {
        this.categoryId = categoryId;
        this.amount = amount;
        this.durationMonths = durationMonths;
    }

    public Long getCategoryId() {
        return categoryId;
    }

    public BigDecimal getAmount() {
        return amount;
    }

    public Integer getDurationMonths() {
        return durationMonths;
    }
}
