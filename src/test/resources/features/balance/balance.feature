@balance
Feature: Balance queries

  As an authenticated user
  I want to consult my financial balance
  So that I know my net income versus expenses

  Background:
    Given Ana is authenticated against the finance API

  @happy-path @smoke
  Scenario Outline: Current month balance
    When she requests the current month balance
    Then the API responds with status code <status>
    And the response body has a non-empty "<field>" field

    Examples:
      | status | field       |
      | 200    | balanceNeto |

  @happy-path
  Scenario Outline: Balance for a period
    When she requests the balance for the current month period
    Then the API responds with status code <status>
    And the response body has a non-empty "<field>" field

    Examples:
      | status | field       |
      | 200    | balanceNeto |
