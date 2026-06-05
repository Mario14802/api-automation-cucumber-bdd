@RegisterFeature
Feature: User Registration API
  Users can register new accounts using different inputs and receive appropriate responses

  Scenario Outline: Register new account with different inputs
    Given the user prepares a registration request with "<usernameKey>", "<emailKey>", "<passwordKey>"
    When the user sends a POST request to register
    Then the Register response status should be <status>
    And the Register response should contain "<expectedMessage>"

    Examples:
      | usernameKey           | emailKey          | passwordKey       | status | expectedMessage                           |
      | fresh username        | fresh email       | valid password    | 201    | Registration successful                   |
      | new username          | example email     | valid password    | 409    | not yet confirmed                         |
      | unique username       | existing email    | valid password    | 400    | An account with this email already exists |
      | existing username     | invalid email     | valid password    | 400    | One or more validation errors occurred    |
      | another new username  | example email     | valid password    | 409    | not yet confirmed                         |
      | new username          | malformed email   | valid password    | 400    | One or more validation errors occurred    |
      | new username          | valid email       | weak password     | 400    | One or more validation errors occurred    |
      | new username          | valid email       | short password    | 400    | One or more validation errors occurred    |
      | new username          | valid email       | empty             | 400    | One or more validation errors occurred    |
