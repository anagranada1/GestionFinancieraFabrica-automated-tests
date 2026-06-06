@category
Feature: Category management

  As an authenticated user of the finance application
  I want to create and retrieve my categories
  So that I can organize my income and expenses

  Background:
    Given Ana is authenticated against the finance API

  @happy-path @smoke
  Scenario: Create a new category
    When she creates a new category with random data
    Then the API responds with status code 200
    And the response contains the created category data

  @happy-path
  Scenario: Retrieve a created category by its id
    Given she has created a new category
    When she requests that category by its id
    Then the API responds with status code 200
    And the returned category matches the created one
