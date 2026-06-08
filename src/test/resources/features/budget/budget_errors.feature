@budget @negative
Feature: Budget errors

  As an authenticated user
  I want clear errors when I misuse the budget API
  So that my budgets stay consistent

  Background:
    Given Ana is authenticated against the finance API

  @not-found
  Scenario Outline: Deleting a non-existent budget returns not found
    When she tries to delete a budget with id "<id>"
    Then the API responds with status code <status>

    Examples:
      | id        | status |
      | 999999999 | 404    |

  @validation
  Scenario Outline: Creating a duplicate active budget for the same category is rejected
    Given she has created a category named "<category_name>"
    And she has created a budget of <amount> for <duration> months for that category
    When she creates a budget of <amount> for <duration> months for that category
    Then the API responds with status code <status>

    Examples:
      | category_name | amount | duration | status |
      | Gym           | 80000  | 2        | 400    |
