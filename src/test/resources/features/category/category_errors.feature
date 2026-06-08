@category @negative
Feature: Category errors

  As an authenticated user
  I want clear errors when I use the category API incorrectly
  So that I can fix my requests

  Background:
    Given Ana is authenticated against the finance API

  @not-found
  Scenario Outline: Requesting a non-existent category returns not found
    When she requests a category with id "<id>"
    Then the API responds with status code <status>

    Examples:
      | id        | status |
      | 999999999 | 404    |

  @validation
  Scenario Outline: Creating a category with a blank name is rejected
    When she tries to create a category with a blank name
    Then the API responds with status code <status>

    Examples:
      | status |
      | 400    |
