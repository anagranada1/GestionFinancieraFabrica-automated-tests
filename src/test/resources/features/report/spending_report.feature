@report
Feature: Spending reports

  As an authenticated user
  I want to consult spending distribution and comparative reports
  So that I can understand my spending habits

  Background:
    Given Ana is authenticated against the finance API

  @happy-path @smoke
  Scenario Outline: Current month spending report
    When she requests the current month spending report
    Then the API responds with status code <status>
    And the response body has a non-empty "<field>" field

    Examples:
      | status | field |
      | 200    | month |

  @happy-path
  Scenario Outline: Comparative spending report
    When she requests the comparative spending report for the current month
    Then the API responds with status code <status>

    Examples:
      | status |
      | 200    |
