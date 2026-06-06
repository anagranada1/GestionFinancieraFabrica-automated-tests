package com.finanzas.apitests.questions;

import net.serenitybdd.rest.SerenityRest;
import net.serenitybdd.screenplay.Question;

/**
 * Question: the HTTP status code of the last response.
 */
public final class ResponseStatusCode {

    private ResponseStatusCode() {
    }

    public static Question<Integer> value() {
        return Question.about("the response status code")
                .answeredBy(actor -> SerenityRest.lastResponse().statusCode());
    }
}
