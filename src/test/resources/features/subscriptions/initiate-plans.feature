@InitiateSubscription
Feature: Initiate subscription with different plans and payment methods
  Authenticated users can start a subscription for various plans using supported payment methods.

  Scenario Outline: Initiate subscription for active plan
    Given the user prepares login request with "<email>" and "<password>"
    When the user sends a POST request to login
    Then the response status should be <loginStatus>

    Given I chose the plan that has "<planId>" and the payment method which is "<paymentMethod>"
    And I may have a promotion code "<promoCode>" if available
    When I initiate the subscription
    Then the subscription response status should be <subscriptionStatus>
    And I should be directed to the payment gateway

    Examples:
      | email           | password       | loginStatus | planId | paymentMethod | subscriptionStatus | promoCode |
      | confirmed email | valid password | 200         | 2      | card          | 200                |           |

  Scenario Outline: Initiate subscription with invalid plan is rejected
    Given the user prepares login request with "<email>" and "<password>"
    When the user sends a POST request to login
    Then the response status should be 200

    Given I chose the plan that has "<planId>" and the payment method which is "<paymentMethod>"
    And I may have a promotion code "" if available
    When I initiate the subscription
    Then the subscription response status should be <subscriptionStatus>

    Examples:
      | email           | password       | planId | paymentMethod | subscriptionStatus |
      | confirmed email | valid password | 1      | card          | 422                |
      | confirmed email | valid password | 3      | card          | 400                |
