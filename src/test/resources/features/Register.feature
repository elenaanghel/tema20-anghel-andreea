Feature: User registration functionality

  As a HapifyMe user
  I want to register a new account
  So that I can create my personal account

  Scenario: Successful user registration
    Given I have valid registration details
    When I register a new HapifyMe user
    Then the user should be successfully registered
    And I should receive a valid API key and user ID