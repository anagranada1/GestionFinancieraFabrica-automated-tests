@smoke
Feature: Test harness smoke check

  Sanity check that the Serenity + Cucumber + JUnit 5 wiring runs and that the
  API base URL is resolved from configuration (never hard-coded).

  Scenario: The configured API base URL is available
    Given the API test configuration is loaded
    Then a non-empty API base URL is resolved
