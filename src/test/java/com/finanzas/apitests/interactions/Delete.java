package com.finanzas.apitests.interactions;

import net.serenitybdd.screenplay.Performable;

/**
 * Reusable, low-level DELETE interaction with optional Bearer authentication.
 */
public final class Delete {

    private Delete() {
    }

    public static Performable from(String resource) {
        return net.serenitybdd.screenplay.rest.interactions.Delete.from(resource);
    }

    public static Performable from(String resource, String token) {
        return net.serenitybdd.screenplay.rest.interactions.Delete.from(resource)
                .with(request -> request.header("Authorization", Rest.bearer(token)));
    }
}
