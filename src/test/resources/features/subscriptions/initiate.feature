@InitiateSubscription
Feature: Initiate subscription

  Scenario Outline: Initiate subscription
    Given the user prepares login request with "<email>" and "<password>"
    When the user sends a POST request to login
    Then the response status should be <status>

    Given I chose the plan that has "<planId>" and the payment method which is "<paymentMethod>"
    And I may have a promotion code "<promoCode>" if available
    When I initiate the subscription
    Then the subscription response status should be <subscriptionStatus>
    And I should be directed to the payment gateway

    Examples:
      | email             | password         | status | planId | paymentMethod | subscriptionStatus | promoCode |
      | confirmed email   | valid password   | 200    | 2      | card          | 200                |           |
      | unconfirmed email | valid password   | 200    | 2      | card          | 403                |           |
      | invalid email     | invalid password | 401  | 1      | card          | 401                |           |
      | valid email       | invalid password | 401  | 2      | card          | 401                |           |