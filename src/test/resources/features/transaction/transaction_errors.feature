@transaction @negative
Feature: Transaction errors

  As an authenticated user
  I want clear errors when I register invalid transactions
  So that my financial data stays consistent

  Background:
    Given Ana is authenticated against the finance API

  @validation
  Scenario Outline: Registering a transaction with an invalid type is rejected
    Given she has created a category named "<category_name>"
    When she registers a "<type>" transaction of <amount> for that category
    Then the API responds with status code <status>

    Examples:
      | category_name | type    | amount | status |
      | Misc          | INVALID | 10000  | 400    |

  @not-found
  Scenario Outline: Registering a transaction for a non-existent category returns not found
    When she registers a "<type>" transaction of <amount> for a non-existent category
    Then the API responds with status code <status>

    Examples:
      | type  | amount | status |
      | GASTO | 10000  | 404    |
