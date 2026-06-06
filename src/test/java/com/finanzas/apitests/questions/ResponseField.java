package com.finanzas.apitests.questions;

import net.serenitybdd.rest.SerenityRest;
import net.serenitybdd.screenplay.Question;

/**
 * Question: read a field from the last JSON response by its JsonPath
 * expression (e.g. {@code "token"}, {@code "id"}, {@code "data[0].name"}).
 */
public final class ResponseField {

    private ResponseField() {
    }

    public static Question<String> at(String jsonPath) {
        return Question.about("the response field '" + jsonPath + "'")
                .answeredBy(actor -> SerenityRest.lastResponse().jsonPath().getString(jsonPath));
    }

    public static Question<Object> objectAt(String jsonPath) {
        return Question.about("the response value '" + jsonPath + "'")
                .answeredBy(actor -> SerenityRest.lastResponse().jsonPath().get(jsonPath));
    }
}
