Feature: SauceDemo Login

  Scenario: Login with valid credentials
    Given I am on the login page
    When I enter valid credentials
    And I click the login button
    Then I should see the products page

   Scenario Outline: Login with invalid credentials - <caseId>
    Given I am on the login page
    When I enter credentials from test data "<caseId>"
    And I click the login button
    Then I should see the expected error message
    
    Examples:
      | caseId |
      | TC01   |
      | TC02   |
      | TC03   |
      | TC04   |