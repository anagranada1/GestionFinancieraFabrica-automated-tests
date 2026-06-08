@auth @negative
Feature: Authentication errors

  As the finance application
  I want to reject invalid authentication attempts
  So that only valid users can access the system

  @validation
  Scenario Outline: Login with invalid credentials is rejected
    When "<actor>" tries to log in with email "<email>" and password "<password>"
    Then the API responds with status code <status>

    Examples:
      | actor | email                | password    | status |
      | Mara  | ghost@example.com    | WrongPass1! | 401    |
      | Mara  | nobody@example.com   | Another9!   | 401    |

  @validation
  Scenario Outline: Registration with an invalid password is rejected
    When "<actor>" tries to register with the invalid password "<password>"
    Then the API responds with status code <status>

    Examples:
      | actor | password | status |
      | Leo   | 123      | 400    |
      | Leo   | short    | 400    |
