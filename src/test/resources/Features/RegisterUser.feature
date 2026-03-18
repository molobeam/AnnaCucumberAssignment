Feature: Register a new user on Ndosi practice page
  In order to use the practice application
  As a visitor
  I want to register an account using the registration form on the practice page

  Background:
    Given the practice registration page is open

  Scenario Outline: Successful registration with valid data
    When I click sign on to register link
    And I enter a random first name into the first name field
    And I enter a random last name into the last name field
    And I enter a random email into the email field
    And I enter a random password into the password field
    And I enter a random confirm password in the confirm password field
    And I select "<Group>" from the group field
    And I click the Create Account button
    Then I should see a confirmation message containing "<ConfirmText>"

    Examples:
      | Group                 | ConfirmText                                                                  |
      | 1st Group 2026 (2026) | Registration submitted successfully. Your account is pending admin approval. |




