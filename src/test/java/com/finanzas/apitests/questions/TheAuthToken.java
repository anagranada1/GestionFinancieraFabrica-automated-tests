package com.finanzas.apitests.questions;

import com.finanzas.apitests.support.SessionKeys;
import net.serenitybdd.screenplay.Question;

/**
 * Question: the JWT remembered by the actor after logging in.
 */
public final class TheAuthToken {

    private TheAuthToken() {
    }

    public static Question<String> remembered() {
        return Question.about("the remembered auth token")
                .answeredBy(actor -> actor.recall(SessionKeys.AUTH_TOKEN));
    }
}
