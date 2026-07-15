package steps;

import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.junit.Assert;
import utils.CommonMethods;

public class UpdateContactDetailSteps extends CommonMethods {

    @When("ESS user navigates to My Info and Contact Details")
    public void ess_user_navigates_to_my_info_and_contact_details() {
        click(updateContactDetailPage.myInfoMenu);
        click(updateContactDetailPage.contactDetailsTab);
        waitForVisibilityOfElement(updateContactDetailPage.contactDetailsHeader);
    }

    @When("ESS user enters address information")
    public void ess_user_enters_address_information() {
        setValue(updateContactDetailPage.street1Field, "123 Main Street");
        setValue(updateContactDetailPage.street2Field, "Apt 10");
        setValue(updateContactDetailPage.cityField, "Oakley");
        setValue(updateContactDetailPage.stateField, "California");
        setValue(updateContactDetailPage.zipCodeField, "94561");
    }

    @When("ESS user selects a country")
    public void ess_user_selects_a_country() {
        click(updateContactDetailPage.countryDropdown);
        click(updateContactDetailPage.unitedStatesOption);
    }

    @When("ESS user enters telephone information")
    public void ess_user_enters_telephone_information() {
        setValue(updateContactDetailPage.homePhoneField, "9255551111");
        setValue(updateContactDetailPage.mobilePhoneField, "9255552222");
        setValue(updateContactDetailPage.workPhoneField, "9255553333");
    }

    @When("ESS user enters email information")
    public void ess_user_enters_email_information() {
        setValue(updateContactDetailPage.workEmailField, "hamid.work@test.com");
        setValue(updateContactDetailPage.otherEmailField, "hamid.personal@test.com");
    }

    @When("ESS user clicks the Save button for contact details")
    public void ess_user_clicks_the_save_button_for_contact_details() {
        click(updateContactDetailPage.saveButton);
    }

    @Then("the contact details should be saved successfully")
    public void the_contact_details_should_be_saved_successfully() {
        waitForVisibilityOfElement(updateContactDetailPage.contactDetailsHeader);
        Assert.assertTrue(updateContactDetailPage.contactDetailsHeader.isDisplayed());
    }
}