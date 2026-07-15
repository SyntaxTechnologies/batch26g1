package steps;

import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.junit.Assert;
import utils.CommonMethods;

public class AddUsernameSteps extends CommonMethods {

    @When("admin navigates to the Add User page")
    public void admin_navigates_to_the_add_user_page() {
        click(addUsernamePage.adminMenu);
        click(addUsernamePage.addButton);
    }

    @When("admin selects ESS as the user role")
    public void admin_selects_ess_as_the_user_role() {
        click(addUsernamePage.userRoleDropdown);
        click(addUsernamePage.essOption);
    }

    @When("admin selects an existing employee")
    public void admin_selects_an_existing_employee() {
        setValue(addUsernamePage.employeeNameField, "Automation Hamid");
        click(addUsernamePage.firstEmployeeOption);
    }

    @When("admin selects Enabled as the status")
    public void admin_selects_enabled_as_the_status() {
        click(addUsernamePage.statusDropdown);
        click(addUsernamePage.enabledOption);
    }

    @When("admin enters a unique username")
    public void admin_enters_a_unique_username() {
        String uniqueUsername = "hamid" + System.currentTimeMillis();
        setValue(addUsernamePage.usernameField, uniqueUsername);
    }

    @When("admin enters a valid password and confirm password")
    public void admin_enters_a_valid_password_and_confirm_password() {
        String password = "HrmSecure@2026";
        setValue(addUsernamePage.passwordField, password);
        setValue(addUsernamePage.confirmPasswordField, password);
    }

    @When("admin clicks the Save button")
    public void admin_clicks_the_save_button() {
        click(addUsernamePage.saveButton);
    }

    @Then("the ESS user should be created successfully")
    public void the_ess_user_should_be_created_successfully() {
        waitForVisibilityOfElement(addUsernamePage.systemUsersHeader);
        Assert.assertTrue(addUsernamePage.systemUsersHeader.isDisplayed());
    }
}