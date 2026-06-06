package com.finanzas.apitests.config;

/**
 * Central place for the REST resource paths exposed by the
 * GestionFinancieraFabrica backend. Only relative paths are kept here; the base
 * URL is resolved separately from configuration.
 */
public final class Endpoints {

    private Endpoints() {
    }

    // Authentication
    public static final String AUTH_REGISTER = "/api/v1/auth/register";
    public static final String AUTH_LOGIN = "/api/v1/auth/login";

    // Resources (real backend paths, in Spanish)
    public static final String CATEGORIES = "/api/v1/categorias";
    public static final String TRANSACTIONS = "/api/v1/transacciones";
    public static final String BUDGETS = "/api/v1/presupuestos";
    public static final String BALANCE = "/api/v1/balance";
    public static final String RECOMMENDATIONS = "/api/v1/recomendaciones";
    public static final String SPENDING_REPORT = "/api/v1/reportes";
}
