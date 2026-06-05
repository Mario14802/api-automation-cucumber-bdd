@Login
Feature: User Login API
  Users sign in to the system using different credentials and receive a token for authentication.
  Scenario outlines run the same steps with different input data.

  Scenario Outline: Login with different credentials
    Given the user prepares login request with "<username>" and "<password>"
    When the user sends a POST request to login
    Then the response status should be <status>

    Examples:
      | username        | password         | status |
      | valid email     | valid password   | 200    |
      | invalid email   | valid password   | 401    |
      | valid email     | invalid password | 401    |
      | unknown email   | valid password   | 401    |
      | valid email     | empty            | 400    |
      | empty           | valid password   | 400    |
      | empty           | empty            | 400    |
      | malformed email | valid password   | 401    |

  Scenario Outline: Successful login returns an authentication token
    Given the user prepares login request with "<username>" and "<password>"
    When the user sends a POST request to login
    Then the login response should include a valid token

    Examples:
      | username        | password       |
      | valid email     | valid password |
      | confirmed email | valid password |
