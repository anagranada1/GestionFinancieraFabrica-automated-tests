package com.finanzas.apitests.interactions;

import com.finanzas.apitests.support.Json;
import io.restassured.http.ContentType;
import net.serenitybdd.screenplay.Performable;

/**
 * Reusable, low-level POST interaction. Serializes the body model to JSON and
 * optionally attaches a Bearer token. Built on top of serenity-screenplay-rest.
 */
public final class Post {

    private Post() {
    }

    /** POST a JSON body without authentication. */
    public static Performable to(String resource, Object body) {
        return net.serenitybdd.screenplay.rest.interactions.Post.to(resource)
                .with(request -> request
                        .contentType(ContentType.JSON)
                        .body(Json.toJson(body)));
    }

    /** POST a JSON body with an {@code Authorization: Bearer <token>} header. */
    public static Performable to(String resource, Object body, String token) {
        return net.serenitybdd.screenplay.rest.interactions.Post.to(resource)
                .with(request -> request
                        .contentType(ContentType.JSON)
                        .header("Authorization", Rest.bearer(token))
                        .body(Json.toJson(body)));
    }
}
