@security @negative
Feature: Unauthorized access

  As the finance application
  I want to reject requests without a valid token
  So that protected resources stay private

  @unauthorized
  Scenario Outline: Accessing a protected resource without a token is rejected
    When an anonymous user requests the protected resource "<resource>"
    Then the API responds with status code <status>

    Examples:
      | resource                    | status |
      | /api/v1/categorias          | 403    |
      | /api/v1/transacciones       | 403    |
      | /api/v1/presupuestos        | 403    |
      | /api/v1/balance/mes-actual  | 403    |
      | /api/v1/recomendaciones     | 403    |
      | /api/v1/reportes/current-month | 403 |
