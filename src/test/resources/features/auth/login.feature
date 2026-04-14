@LoginFeature
Feature: User Login API
  Users sign in to the system using different credentials and receive a token for authentication
  scenario outline is used because it is a template for multiple test cases with different input data. It allows us to run the same test steps with various combinations of username, password, expected status,
  and message.

  Scenario Outline: Login with different credentials
    Given the user prepares login request with "<username>" and "<password>"
    When the user sends a POST request to login
    Then the response status should be <status>


    Examples:
      | username        | password        | status |
      | valid email     | valid password  | 200    |
      | invalid email   | valid password  | 401    |
      | valid email     | invalid password| 401    |
      | empty           | empty           | 400    |