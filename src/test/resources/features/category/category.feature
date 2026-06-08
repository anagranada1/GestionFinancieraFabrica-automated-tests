@category
Feature: Category management

  As an authenticated user of the finance application
  I want to create, retrieve, list, update and delete my categories
  So that I can organize my income and expenses

  Background:
    Given Ana is authenticated against the finance API

  @happy-path @smoke
  Scenario Outline: Create a new category
    When she creates a category named "<category_name>"
    Then the API responds with status code <status>
    And the response contains the created category data

    Examples:
      | category_name | status |
      | Groceries     | 200    |
      | Entertainment | 200    |

  @happy-path
  Scenario Outline: Retrieve a created category by its id
    Given she has created a category named "<category_name>"
    When she requests that category by its id
    Then the API responds with status code <status>
    And the returned category matches the created one

    Examples:
      | category_name | status |
      | Transport     | 200    |

  @happy-path
  Scenario Outline: List categories
    Given she has created a category named "<category_name>"
    When she lists her categories
    Then the API responds with status code <status>
    And the category list contains the created category

    Examples:
      | category_name | status |
      | Health        | 200    |

  @happy-path
  Scenario Outline: Update a category
    Given she has created a category named "<category_name>"
    When she updates that category to "<new_name>"
    Then the API responds with status code <status>
    And the response reflects the updated name

    Examples:
      | category_name | new_name   | status |
      | Education     | Learning   | 200    |

  @happy-path
  Scenario Outline: Delete a category
    Given she has created a category named "<category_name>"
    When she deletes that category
    Then the API responds with status code <status>

    Examples:
      | category_name | status |
      | Travel        | 204    |
