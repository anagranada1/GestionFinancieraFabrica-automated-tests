package com.finanzas.apitests.stepdefinitions;

import com.finanzas.apitests.config.ApiConfig;
import io.cucumber.java.Before;
import net.serenitybdd.screenplay.actors.Cast;
import net.serenitybdd.screenplay.actors.OnStage;
import net.serenitybdd.screenplay.rest.abilities.CallAnApi;

/**
 * Cucumber hook that sets the Screenplay stage before every scenario. Every
 * actor is given the {@link CallAnApi} ability pointing at the configured
 * base URL, so the URL is resolved from configuration and never hard-coded.
 */
public class Hooks {

    @Before
    public void setTheStage() {
        OnStage.setTheStage(
                Cast.whereEveryoneCan(CallAnApi.at(ApiConfig.baseUrl())));
    }
}
