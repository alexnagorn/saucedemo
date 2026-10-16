Feature: User authentication to SauceDemo

  Background:
    Given I am on the SauceDemo login page

  Scenario: Login with valid credentials
    When the user signs in with username "standard_user" and password "secret_sauce"
    Then the user is logged in successfully

  Scenario Outline: Login is rejected for every invalid credential combination
    When the user signs in with username "<username>" and password "<password>"
    Then the user should see an error message "<error>"

    Examples:
      | username        | password       | error                                                                     |
      | invalid_user    | secret_sauce   | Epic sadface: Username and password do not match any user in this service |
      | standard_user   | wrong_password | Epic sadface: Username and password do not match any user in this service |
      | invalid_user    | wrong_password | Epic sadface: Username and password do not match any user in this service |
      |                 | secret_sauce   | Epic sadface: Username is required                                        |
      | standard_user   |                | Epic sadface: Password is required                                        |
      | locked_out_user | secret_sauce   | Epic sadface: Sorry, this user has been locked out.                       |


