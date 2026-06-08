@recommendation
Feature: Financial recommendations

  As an authenticated user
  I want to receive personalized financial recommendations
  So that I can improve my financial habits

  Background:
    Given Ana is authenticated against the finance API

  @happy-path
  Scenario Outline: Get financial recommendations
    When she requests her financial recommendations
    Then the API responds with status code <status>

    Examples:
      | status |
      | 200    |
