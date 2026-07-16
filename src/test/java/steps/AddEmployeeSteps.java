package steps;

import io.cucumber.java.en.*;
import org.junit.Assert;
import utils.CommonMethods;
import utils.ConfigReader;

public class AddEmployeeSteps<String> extends CommonMethods {


    @Given("User is logged into the HRM application")
    public void user_is_logged_into_the_hrm_application() {

        setValue(loginPage.username,
                ConfigReader.getProperty("username"));

        setValue(loginPage.password,
                ConfigReader.getProperty("password"));

        click(loginPage.submitButton);

        Assert.assertTrue(
                dashboardPage.dashboardHeader.isDisplayed()
        );
    }


    @When("user navigates to Add Employee page")
    public void user_navigates_to_add_employee_page() {

        addEmployeePage.navigateToAddEmployee();

    }


    @When("user enters employee first name {string} middle name {string} and last name {string}")
    public void user_enters_employee_details(
            String first,
            String middle,
            String last
    ) {

        addEmployeePage.enterEmployeeDetails((java.lang.String) first, (java.lang.String) middle, (java.lang.String) last);

    }


    @When("user clicks save button")
    public void user_clicks_save_button() {

        addEmployeePage.clickSave();

    }


    @Then("employee should be added successfully")
    public void employee_should_be_added_successfully() {

        Assert.assertTrue(
                addEmployeePage.employeeAdded()
        );

    }

}