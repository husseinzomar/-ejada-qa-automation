Feature: SauceDemo Checkout

  Scenario: Purchase the two most expensive products

    Given I am on the login page
    When I enter valid credentials
    And I click the login button
    Then I should see the products page

    When I add the two most expensive products to the cart
    And I open the shopping cart
    Then I should see the cart page
    And the cart should contain the selected products

    When I click the checkout button
    Then I should see the checkout information page

    When I enter checkout information "Test" "User" "24231"
    And I click the continue button
    Then I should see the checkout overview page
    And the item subtotal should match the selected products prices
    And the checkout overview URL should be correct

    When I click the finish button
    Then I should see the checkout complete page
    And I should see the order success message
    And I should see the order dispatch message