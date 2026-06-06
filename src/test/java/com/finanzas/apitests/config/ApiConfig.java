package com.finanzas.apitests.config;

import net.serenitybdd.model.environment.EnvironmentSpecificConfiguration;
import net.thucydides.model.environment.SystemEnvironmentVariables;
import net.thucydides.model.util.EnvironmentVariables;

/**
 * Resolves test configuration (such as the API base URL) from
 * {@code serenity.conf}, system properties or environment variables.
 * The base URL is never hard-coded in the code.
 */
public final class ApiConfig {

    private static final String BASE_URL_PROPERTY = "restapi.baseurl";

    private ApiConfig() {
    }

    /**
     * @return the API base URL for the active environment.
     */
    public static String baseUrl() {
        EnvironmentVariables environmentVariables =
                SystemEnvironmentVariables.createEnvironmentVariables();
        return EnvironmentSpecificConfiguration.from(environmentVariables)
                .getProperty(BASE_URL_PROPERTY);
    }
}
