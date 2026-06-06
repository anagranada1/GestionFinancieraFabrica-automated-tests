package com.finanzas.apitests.interactions;

import com.finanzas.apitests.support.Json;
import io.restassured.http.ContentType;
import net.serenitybdd.screenplay.Performable;

/**
 * Reusable, low-level PATCH interaction with optional Bearer authentication.
 */
public final class Patch {

    private Patch() {
    }

    public static Performable to(String resource, Object body) {
        return net.serenitybdd.screenplay.rest.interactions.Patch.to(resource)
                .with(request -> request
                        .contentType(ContentType.JSON)
                        .body(Json.toJson(body)));
    }

    public static Performable to(String resource, Object body, String token) {
        return net.serenitybdd.screenplay.rest.interactions.Patch.to(resource)
                .with(request -> request
                        .contentType(ContentType.JSON)
                        .header("Authorization", Rest.bearer(token))
                        .body(Json.toJson(body)));
    }
}
