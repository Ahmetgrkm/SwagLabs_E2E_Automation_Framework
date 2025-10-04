@smoke @checkout
Feature: Checkout flow on SwagLabs

  Background:
    Given I open the application

  Scenario: Successful checkout with valid user
    When I login with "standard_user" and "secret_sauce"
    And I add first product to cart
    And I go to cart
    And I begin checkout with firstname "John" lastname "Doe" postal "12345"
    Then I should see order overview

  Scenario Outline: Invalid login shows error
    When I login with "<user>" and "<pass>"
    Then I should see login error

    Examples:
      | user          | pass             |
      | locked_out_user | secret_sauce   |
      | wrong_user    | wrong_pass       |
