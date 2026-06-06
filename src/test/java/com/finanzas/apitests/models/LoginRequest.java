package com.finanzas.apitests.models;

import com.fasterxml.jackson.annotation.JsonProperty;

/**
 * Request model for {@code POST /api/v1/auth/login}.
 */
public class LoginRequest {

    @JsonProperty("email")
    private final String email;

    @JsonProperty("contrasena")
    private final String password;

    public LoginRequest(String email, String password) {
        this.email = email;
        this.password = password;
    }

    public String getEmail() {
        return email;
    }

    public String getPassword() {
        return password;
    }
}
