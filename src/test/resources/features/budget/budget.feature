@budget
Feature: Budget management

  As an authenticated user
  I want to manage budgets per category
  So that I can control my spending

  Background:
    Given Ana is authenticated against the finance API

  @happy-path @smoke
  Scenario Outline: Create a budget
    Given she has created a category named "<category_name>"
    When she creates a budget of <amount> for <duration> months for that category
    Then the API responds with status code <status>
    And the response contains the created budget data

    Examples:
      | category_name | amount  | duration | status |
      | Utilities     | 300000  | 3        | 200    |
      | Rent          | 1200000 | 0        | 200    |

  @happy-path
  Scenario Outline: List budgets
    Given she has created a category named "<category_name>"
    And she has created a budget of <amount> for <duration> months for that category
    When she lists her budgets
    Then the API responds with status code <status>
    And the response is a non-empty list

    Examples:
      | category_name | amount | duration | status |
      | Savings       | 500000 | 6        | 200    |

  @happy-path
  Scenario Outline: Update a budget
    Given she has created a category named "<category_name>"
    And she has created a budget of <amount> for <duration> months for that category
    When she updates that budget to <new_amount> for <new_duration> months
    Then the API responds with status code <status>

    Examples:
      | category_name | amount | duration | new_amount | new_duration | status |
      | Transport     | 200000 | 2        | 350000     | 4            | 200    |

  @happy-path
  Scenario Outline: Delete a budget
    Given she has created a category named "<category_name>"
    And she has created a budget of <amount> for <duration> months for that category
    When she deletes that budget
    Then the API responds with status code <status>

    Examples:
      | category_name | amount | duration | status |
      | Leisure       | 150000 | 1        | 204    |

  @happy-path
  Scenario Outline: Budget vs spending comparison
    When she requests the budget comparison
    Then the API responds with status code <status>

    Examples:
      | status |
      | 200    |
