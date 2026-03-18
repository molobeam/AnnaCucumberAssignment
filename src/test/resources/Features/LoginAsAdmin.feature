Feature: User Login as Admin on Ndosi practice page
  In order to access admin features
  As an admin user
  I want to log in to the practice application using valid credentials

  Background:
    Given the practice login page is open

  Scenario Outline: Successful login with valid credentials
    When I enter a valid email into the email field <email>
    And I enter a valid password into the password field <password>
    And I click the Login button
    Then I should see a welcome message containing "Welcome, Admin!"
    When I click admin profile to select admin panel
    And I click approval tab to view pending user registrations
    And I search pending user by name <name>
    And I click approve button to approve the user registration
    Then I should see a confirmation message containing approval message "User approved successfully."

    Examples:
      | email      | password     |name|
      | admin@gmail.com | @12345678|qcITUT lTOWCV|
