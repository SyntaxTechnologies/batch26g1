package pages;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class EmployeePersonalDetailsPage extends BasePage {


    @FindBy(xpath="//label[text()='Employee Id']/following::input[1]")
    public WebElement employeeId;


    public String getEmployeeId(){

        return employeeId.getAttribute("value");

    }

}