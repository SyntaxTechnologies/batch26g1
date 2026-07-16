package pages;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class AddEmployeePage extends BasePage {


    @FindBy(xpath = "//span[text()='PIM']")
    public WebElement pimMenu;


    @FindBy(xpath = "//a[text()='Add Employee']")
    public WebElement addEmployeeLink;


    @FindBy(name = "firstName")
    public WebElement firstName;


    @FindBy(name = "middleName")
    public WebElement middleName;


    @FindBy(name = "lastName")
    public WebElement lastName;


    @FindBy(xpath = "//*[@id=\"app\"]/div[1]/div[2]/div[2]/div/div/form/div[1]/div[2]/div[1]/div[2]/div/div/div[2]/input")
    public WebElement employeeId;


    @FindBy(xpath = "//button[@type='submit']")
    public WebElement saveButton;


    @FindBy(xpath = "//h6[text()='Personal Details']")
    public WebElement personalDetailsHeader;


    @FindBy(xpath = "//*[@id=\"app\"]/div[1]/div[2]/div[2]/div/div/form/div[1]/div[2]/div[1]/div[1]/div/div/div[2]/div[3]/span")
    public WebElement lastNameError;



    public void navigateToAddEmployee() {

        click(pimMenu);
        click(addEmployeeLink);

    }



    public void enterEmployeeDetails(String first, String middle, String last) {

        setValue(firstName, first);

        if(!middle.isEmpty()){
            setValue(middleName, middle);
        }

        if(!last.isEmpty()){
            setValue(lastName, last);
        }

    }



    public void clickSave() {

        click(saveButton);

    }



    public boolean employeeAdded() {

        waitForVisibilityOfElement(personalDetailsHeader);

        return personalDetailsHeader.isDisplayed();

    }



    public void leaveEmployeeIdBlank(){


    }



    public void enterEmployeeId(String id){

        setValue(employeeId,id);

    }



    public boolean isLastNameRequiredDisplayed(){

        return lastNameError.isDisplayed();

    }


}