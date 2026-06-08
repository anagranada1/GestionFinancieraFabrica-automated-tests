package com.finanzas.apitests.support;

/**
 * Keys used to store and recall values from an actor's memory across steps.
 */
public final class SessionKeys {

    /** The JWT obtained after a successful login. */
    public static final String AUTH_TOKEN = "authToken";

    /** The credentials of the user authenticated in the current scenario. */
    public static final String CURRENT_CREDENTIALS = "currentCredentials";

    /** The id of the last category created in the current scenario. */
    public static final String CREATED_CATEGORY_ID = "createdCategoryId";

    /** The name of the last category created in the current scenario. */
    public static final String CREATED_CATEGORY_NAME = "createdCategoryName";

    /** The id of the last budget created in the current scenario. */
    public static final String CREATED_BUDGET_ID = "createdBudgetId";

    private SessionKeys() {
    }
}
