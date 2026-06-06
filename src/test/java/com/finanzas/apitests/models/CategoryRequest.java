package com.finanzas.apitests.models;

import com.fasterxml.jackson.annotation.JsonProperty;

/**
 * Request model for the category endpoints ({@code POST}/{@code PUT}
 * {@code /api/v1/categorias}). Only the {@code nombre} field is required.
 */
public class CategoryRequest {

    @JsonProperty("nombre")
    private final String name;

    public CategoryRequest(String name) {
        this.name = name;
    }

    public String getName() {
        return name;
    }
}
