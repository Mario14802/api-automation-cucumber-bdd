Feature: User Login API
  Users sign in to the system using different credentials and receive a token for authentication
scenario outline is used because it is a template for multiple test cases with different input data. It allows us to run the same test steps with various combinations of username, password, expected status,
  and message.

  Scenario Outline: Login with different credentials
    Given the user prepares login request with "<username>" and "<password>"
    When the user sends a POST request to login
    Then the response status should be <status>


    Examples:
      | username                   | password        | status | message              |
      | mario.atef720@gmail.com    | M123456789@m    | 200    | success              |
      | mario@mail.com             | wrong           | 401    | Unauthorized  |
      |                            |                 | 400    | validation error     |