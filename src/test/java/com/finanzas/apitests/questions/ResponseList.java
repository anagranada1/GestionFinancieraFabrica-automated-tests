package com.finanzas.apitests.questions;

import net.serenitybdd.rest.SerenityRest;
import net.serenitybdd.screenplay.Question;

import java.util.List;

/**
 * Question: read a list from the last JSON response by its JsonPath expression.
 * Use {@code "$"} for the root array, or a field name to project a column
 * (e.g. {@code "nombre"} yields every category name).
 */
public final class ResponseList {

    private ResponseList() {
    }

    public static Question<List<Object>> at(String jsonPath) {
        return Question.about("the response list '" + jsonPath + "'")
                .answeredBy(actor -> SerenityRest.lastResponse().jsonPath().getList(jsonPath));
    }
}
