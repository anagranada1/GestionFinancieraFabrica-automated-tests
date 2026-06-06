package com.finanzas.apitests.support;

import com.fasterxml.jackson.databind.ObjectMapper;

/**
 * Small Jackson helper used to serialize request models (POJOs) into JSON
 * strings. Centralizing the {@link ObjectMapper} keeps serialization
 * deterministic and honours the {@code @JsonProperty} field mappings.
 */
public final class Json {

    private static final ObjectMapper MAPPER = new ObjectMapper();

    private Json() {
    }

    public static String toJson(Object value) {
        try {
            return MAPPER.writeValueAsString(value);
        } catch (Exception e) {
            throw new IllegalStateException("Unable to serialize " + value + " to JSON", e);
        }
    }
}
