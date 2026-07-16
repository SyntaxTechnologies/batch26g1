Feature: Add Employee functionality


  @addemp
  Scenario: Add employee without providing Employee ID

    Given User is logged into the HRM application
    When user navigates to Add Employee page
    And user enters employee first name "John" middle name "A" and last name "Smith"
    And user leaves Employee ID blank
    And user clicks save button
    Then employee should be added successfully



  @addemp
  Scenario: Add employee with a unique Employee ID

    Given User is logged into the HRM application
    When user navigates to Add Employee page
    And user enters employee first name "Mike" middle name "B" and last name "Brown"
    And user enters employee ID "12345"
    And user clicks save button
    Then employee should be added successfully


  @addemp
  Scenario: Add employee with missing required information

    Given User is logged into the HRM application
    When user navigates to Add Employee page
    And user enters employee first name "Sarah" middle name "C" and last name ""
    And user clicks save button
    Then last name required error should be displayed