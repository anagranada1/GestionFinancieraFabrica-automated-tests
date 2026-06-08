package com.finanzas.apitests.stepdefinitions;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import net.serenitybdd.model.environment.EnvironmentSpecificConfiguration;
import net.thucydides.model.util.EnvironmentVariables;
import net.thucydides.model.environment.SystemEnvironmentVariables;

import static org.assertj.core.api.Assertions.assertThat;

/**
 * Smoke step definitions: verify the harness runs end to end and that the API
 * base URL is resolved from {@code serenity.conf} instead of being hard-coded.
 * These are replaced by real Screenplay steps in later stages.
 */
public class SmokeStepDefinitions {

    private final EnvironmentVariables environmentVariables =
            SystemEnvironmentVariables.createEnvironmentVariables();

    private String baseUrl;

    @Given("the API test configuration is loaded")
    public void theApiTestConfigurationIsLoaded() {
        baseUrl = EnvironmentSpecificConfiguration.from(environmentVariables)
                .getProperty("restapi.baseurl");
    }

    @Then("a non-empty API base URL starting with {string} is resolved")
    public void aNonEmptyApiBaseUrlStartingWithIsResolved(String scheme) {
        assertThat(baseUrl)
                .as("restapi.baseurl resolved from configuration")
                .isNotBlank()
                .startsWith(scheme);
    }
}
