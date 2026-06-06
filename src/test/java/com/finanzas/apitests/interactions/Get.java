package com.finanzas.apitests.interactions;

import net.serenitybdd.screenplay.Performable;

/**
 * Reusable, low-level GET interaction with optional Bearer authentication.
 */
public final class Get {

    private Get() {
    }

    public static Performable from(String resource) {
        return net.serenitybdd.screenplay.rest.interactions.Get.resource(resource);
    }

    public static Performable from(String resource, String token) {
        return net.serenitybdd.screenplay.rest.interactions.Get.resource(resource)
                .with(request -> request.header("Authorization", Rest.bearer(token)));
    }
}
