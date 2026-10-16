Feature: Checkout

  Background:
    Given the user is logged into SauceDemo
    And the user adds "sauce-labs-backpack" to the cart
    And the user opens the cart
    And the user starts checkout

  Scenario: Complete an order
    When the user enters checkout information "Alex" "Tester" "1011"
    And the user continues checkout
    And the user finishes checkout
    Then the checkout completion message is "Thank you for your order!"

  Scenario Outline: Checkout requires all customer fields
    When the user enters checkout information "<firstName>" "<lastName>" "<postalCode>"
    And the user continues checkout
    Then the checkout error is "<error>"

    Examples:
      | firstName | lastName | postalCode | error                          |
      |           | Tester   | 1011       | Error: First Name is required  |
      | Alex      |          | 1011       | Error: Last Name is required   |
      | Alex      | Tester   |            | Error: Postal Code is required |

  Scenario: Cancel checkout and return to the cart
    When the user cancels checkout
    Then the cart page is displayed
