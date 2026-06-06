package com.finanzas.apitests.interactions;

/**
 * Shared helpers for the low-level REST interactions.
 */
final class Rest {

    private Rest() {
    }

    static String bearer(String token) {
        return "Bearer " + token;
    }
}
