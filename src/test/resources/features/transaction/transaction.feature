@transaction
Feature: Transaction management

  As an authenticated user
  I want to register and consult my income and expenses
  So that I can track my finances

  Background:
    Given Ana is authenticated against the finance API

  @happy-path @smoke
  Scenario Outline: Register a transaction
    Given she has created a category named "<category_name>"
    When she registers a "<type>" transaction of <amount> for that category
    Then the API responds with status code <status>
    And the response contains the registered transaction data

    Examples:
      | category_name | type    | amount | status |
      | Salary        | INGRESO | 250000 | 200    |
      | Food          | GASTO   | 45000  | 200    |

  @happy-path
  Scenario Outline: List transactions
    Given she has created a category named "<category_name>"
    And she has registered a "<type>" transaction of <amount> for that category
    When she lists her transactions
    Then the API responds with status code <status>
    And the response is a non-empty list

    Examples:
      | category_name | type  | amount | status |
      | Shopping      | GASTO | 30000  | 200    |

  @happy-path
  Scenario Outline: Get the monthly expense summary
    When she requests the expense summary for the current month
    Then the API responds with status code <status>

    Examples:
      | status |
      | 200    |
