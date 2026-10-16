Feature: Shopping cart

  Background:
    Given the user is logged into SauceDemo

  Scenario: Add several products to the cart
    When the user adds "sauce-labs-backpack" to the cart
    And the user adds "sauce-labs-bike-light" to the cart
    Then the cart badge displays "2"
    When the user opens the cart
    Then the cart contains "Sauce Labs Backpack"
    And the cart contains "Sauce Labs Bike Light"

  Scenario: Remove a product from the cart
    When the user adds "sauce-labs-backpack" to the cart
    And the user opens the cart
    And the user removes "sauce-labs-backpack" from the cart
    Then the cart is empty

  Scenario: Continue shopping from the cart
    When the user adds "sauce-labs-backpack" to the cart
    And the user opens the cart
    And the user continues shopping
    Then the inventory page is displayed
