package com.finanzas.apitests.models;

/**
 * Holds the credentials of a user so they can be reused (e.g. register first,
 * then log in with the same email/password).
 */
public class Credentials {

    private final String email;
    private final String password;

    public Credentials(String email, String password) {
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
