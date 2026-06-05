@InitiateSubscription
Feature: Initiate subscription authentication failures
  Subscription initiation must be blocked when login fails or credentials are invalid.

  Scenario Outline: Cannot initiate subscription without successful login
    Given the user prepares login request with "<email>" and "<password>"
    When the user sends a POST request to login
    Then the response status should be <loginStatus>

    Given I chose the plan that has "<planId>" and the payment method which is "<paymentMethod>"
    And I may have a promotion code "" if available
    When I initiate the subscription
    Then the subscription response status should be <subscriptionStatus>

    Examples:
      | email           | password         | loginStatus | planId | paymentMethod | subscriptionStatus |
      | invalid email   | valid password   | 401         | 1      | card          | 401                |
      | valid email     | invalid password | 401         | 2      | card          | 401                |
      | unknown email   | valid password   | 401         | 1      | card          | 401                |
      | malformed email | valid password   | 401         | 1      | card          | 401                |
      | empty           | empty            | 400         | 2      | card          | 401                |
