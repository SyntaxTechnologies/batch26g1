Feature: Add Employee functionality


  @addemp
  Scenario: Admin can add a new employee

    Given User is logged into the HRM application
    When user navigates to Add Employee page
    And user enters employee first name "John" middle name "A" and last name "Smith"
    And user clicks save button
    Then employee should be added successfully