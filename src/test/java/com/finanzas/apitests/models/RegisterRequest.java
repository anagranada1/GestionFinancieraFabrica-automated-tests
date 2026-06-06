package com.finanzas.apitests.models;

import com.fasterxml.jackson.annotation.JsonProperty;

/**
 * Request model for {@code POST /api/v1/auth/register}.
 * JSON field names match the backend contract via {@code @JsonProperty}.
 */
public class RegisterRequest {

    @JsonProperty("primer_nombre")
    private final String firstName;

    @JsonProperty("apellido")
    private final String lastName;

    @JsonProperty("email")
    private final String email;

    @JsonProperty("contrasena")
    private final String password;

    public RegisterRequest(String firstName, String lastName, String email, String password) {
        this.firstName = firstName;
        this.lastName = lastName;
        this.email = email;
        this.password = password;
    }

    public String getFirstName() {
        return firstName;
    }

    public String getLastName() {
        return lastName;
    }

    public String getEmail() {
        return email;
    }

    public String getPassword() {
        return password;
    }
}
