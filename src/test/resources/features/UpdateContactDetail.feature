@addcontact
Feature: Update employee contact details

  Background:
    Given User is on the HRM login page
    When user enters ESS username and password
    And user clicks on login button
    Then user is able to login successfully

  Scenario: ESS user updates contact details successfully
    When ESS user navigates to My Info and Contact Details
    And ESS user enters address information
    And ESS user selects a country
    And ESS user enters telephone information
    And ESS user enters email information
    And ESS user clicks the Save button for contact details
    Then the contact details should be saved successfully