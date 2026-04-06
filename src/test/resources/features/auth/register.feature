Feature: User Registration API
  Users can register new accounts using different inputs and receive appropriate responses

  Scenario Outline: Register new account with different inputs
    Given the user prepares a registration request with "<username>", "<email>", "<password>"
    When the user sends a POST request to register
    Then the Register response status should be <status>
    And the Register response should contain "<expectedMessage>"

    Examples:
      | username    | email                         | password        | status | expectedMessage                                       |
      | mario123    | mero.elking72@gmail.com       | M123456789@m    | 201    | Registration successful                               |
      | mario123    | mario.atef721@gmail.com       | M123456789@m    | 400    | This username is already taken                        |
      | mariokk111  | mario.atef720@gmail.com       | M123456789@m    | 400    | An account with this email already exists             |
      | mario       | invalid email                 | M123456789@m    | 400    | One or more validation errors occurred                |
