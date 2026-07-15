@adduser
Feature: Creating login details for an employee

  Background:
    Given User is on the HRM login page
    When user enters valid username and valid password
    And user clicks on login button
    Then user is able to login successfully

  Scenario: Create login credentials for an existing employee
    When admin navigates to the Add User page
    And admin selects ESS as the user role
    And admin selects an existing employee
    And admin selects Enabled as the status
    And admin enters a unique username
    And admin enters a valid password and confirm password
    And admin clicks the Save button
    Then the ESS user should be created successfully