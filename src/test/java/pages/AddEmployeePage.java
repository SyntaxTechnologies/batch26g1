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


    @FindBy(xpath = "//button[@type='submit']")
    public WebElement saveButton;


    @FindBy(xpath = "//h6[text()='Personal Details']")
    public WebElement personalDetailsHeader;



    public void navigateToAddEmployee(){

        click(pimMenu);
        click(addEmployeeLink);

    }


    public void enterEmployeeDetails(String first, String middle, String last){

        setValue(firstName, first);
        setValue(middleName, middle);
        setValue(lastName, last);

    }


    public void clickSave(){

        click(saveButton);

    }


    public boolean employeeAdded(){

        waitForVisibilityOfElement(personalDetailsHeader);

        return personalDetailsHeader.isDisplayed();

    }

}