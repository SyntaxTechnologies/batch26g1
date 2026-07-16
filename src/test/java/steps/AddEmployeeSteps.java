package steps;


import io.cucumber.java.en.*;
import org.junit.Assert;
import utils.CommonMethods;
import utils.ConfigReader;


public class AddEmployeeSteps extends CommonMethods {



    @Given("User is logged into the HRM application")
    public void user_is_logged_into_the_hrm_application() {


        setValue(
                loginPage.username,
                ConfigReader.getProperty("username")
        );


        setValue(
                loginPage.password,
                ConfigReader.getProperty("password")
        );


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


        addEmployeePage.enterEmployeeDetails(
                first,
                middle,
                last
        );

    }





    @When("user leaves Employee ID blank")
    public void user_leaves_employee_id_blank(){

        addEmployeePage.leaveEmployeeIdBlank();

    }





    @When("user enters employee ID {string}")
    public void user_enters_employee_id(String id){

        addEmployeePage.enterEmployeeId(id);

    }





    @When("user clicks save button")
    public void user_clicks_save_button(){

        addEmployeePage.clickSave();

    }





    @Then("employee should be added successfully")
    public void employee_should_be_added_successfully(){


        Assert.assertTrue(
                addEmployeePage.employeeAdded()
        );

    }





    @Then("last name required error should be displayed")
    public void last_name_required_error_should_be_displayed(){


        Assert.assertTrue(
                addEmployeePage.isLastNameRequiredDisplayed()
        );

    }


}