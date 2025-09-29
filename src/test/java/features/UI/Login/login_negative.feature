@Regression @Smoke @Auth
Feature: User Authentication

  @NegativeLogin
  Scenario: user login with valid credentials
    Given the user is on the HomePage
    When the user clicks on LOG IN button
    And the user enter invalid login details
    Then the user should see a login error message
