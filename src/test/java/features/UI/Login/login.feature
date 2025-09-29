@Regression @Smoke @Auth
Feature: User Authentication

  @HappyLogin
  Scenario: User login with valid credentials
    Given the user is on the HomePage
    When the user enter valid login details
    And the user clicks on LOG IN button
    Then the user should be successfully logged in


#   In the test below, I implemented a logic where, before attempting to log in, the system checks whether the account I want to use already exists by verifying the username at login.
#   If the account does not exist, the system automatically creates a new account with the given credentials and then proceeds to log in using that account.
#   This logic demonstrates my understanding of the Background concept, ensuring that the necessary precondition (an existing account) is always satisfied before executing the main test steps.

#  Background:
#    Given the user account is created or already exists
#
#  @HappyLoginWithRecentlyCreatedAccount
#  Scenario: User login with the recent created account
#    When the user is on the HomePage
#    When the user enter the login details for the new account created
#    And the user clicks on LOG IN button
#    Then the user should be successfully logged in with the specific account