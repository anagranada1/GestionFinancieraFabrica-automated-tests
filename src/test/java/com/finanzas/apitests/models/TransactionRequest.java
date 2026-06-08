package com.finanzas.apitests.models;

import com.fasterxml.jackson.annotation.JsonProperty;

import java.math.BigDecimal;

/**
 * Request model for {@code POST /api/v1/transacciones}.
 * {@code tipo} must be {@code INGRESO} or {@code GASTO}; {@code fecha} is an
 * ISO date string ({@code yyyy-MM-dd}).
 */
public class TransactionRequest {

    @JsonProperty("tipo")
    private final String type;

    @JsonProperty("monto")
    private final BigDecimal amount;

    @JsonProperty("categoriaId")
    private final Long categoryId;

    @JsonProperty("fecha")
    private final String date;

    public TransactionRequest(String type, BigDecimal amount, Long categoryId, String date) {
        this.type = type;
        this.amount = amount;
        this.categoryId = categoryId;
        this.date = date;
    }

    public String getType() {
        return type;
    }

    public BigDecimal getAmount() {
        return amount;
    }

    public Long getCategoryId() {
        return categoryId;
    }

    public String getDate() {
        return date;
    }
}
