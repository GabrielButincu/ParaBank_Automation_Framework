@Regression @Smoke @Registration
Feature: User Registration

  @NegativeRegistration
  Scenario: User fails to register with invalid input data
    Given the user is on the HomePage
    When the user clicks on Register button from HomePage
    Then the user is sent to the Registration Page
    And the user enters invalid registration details
    And the user clicks on REGISTER button from RegistrationPage
    Then the user should see validation errors for invalid input in the password and city fields