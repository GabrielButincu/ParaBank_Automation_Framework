@Regression @Smoke @Registration
Feature: User Registration

  @HappyRegistration
  Scenario: User registers with valid credentials
    Given the user is on the HomePage
    When the user clicks on Register button from HomePage
    And the user is sent to the Registration Page
    When the user enters valid registration details
    And the user clicks on REGISTER button from RegistrationPage
    Then Then the user should be logged in with message "Your account was created successfully. You are now logged in."