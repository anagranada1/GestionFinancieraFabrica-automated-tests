package com.finanzas.apitests.builders;

import com.finanzas.apitests.models.Credentials;
import com.finanzas.apitests.models.LoginRequest;
import com.finanzas.apitests.models.RegisterRequest;
import net.datafaker.Faker;

/**
 * Data builder that produces dynamic, valid user data for each run using
 * Datafaker. The generated password always satisfies the backend rule
 * (min 8 chars, at least one uppercase, one digit and one special character).
 *
 * Bodies are never hard-coded: every {@code aUser()} yields different data.
 */
public class UserBuilder {

    private static final Faker FAKER = new Faker();

    private String firstName;
    private String lastName;
    private String email;
    private String password;

    private UserBuilder() {
        this.firstName = FAKER.name().firstName();
        this.lastName = FAKER.name().lastName();
        this.email = uniqueEmail();
        this.password = validPassword();
    }

    public static UserBuilder aUser() {
        return new UserBuilder();
    }

    public UserBuilder withFirstName(String firstName) {
        this.firstName = firstName;
        return this;
    }

    public UserBuilder withLastName(String lastName) {
        this.lastName = lastName;
        return this;
    }

    public UserBuilder withEmail(String email) {
        this.email = email;
        return this;
    }

    public UserBuilder withPassword(String password) {
        this.password = password;
        return this;
    }

    public RegisterRequest buildRegisterRequest() {
        return new RegisterRequest(firstName, lastName, email, password);
    }

    public LoginRequest buildLoginRequest() {
        return new LoginRequest(email, password);
    }

    public Credentials credentials() {
        return new Credentials(email, password);
    }

    /** Unique address per run to avoid 409 conflicts on registration. */
    private static String uniqueEmail() {
        return "qa." + FAKER.number().digits(10) + "@example.com";
    }

    /**
     * Builds a password matching {@code ^(?=.*[A-Z])(?=.*[0-9])(?=.*[!@#$%^&*]).+$}
     * with a length of at least 8 characters.
     */
    private static String validPassword() {
        return FAKER.regexify("[A-Z]{2}[a-z]{5}[0-9]{2}") + "!";
    }
}
