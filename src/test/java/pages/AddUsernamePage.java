package pages;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class AddUsernamePage extends BasePage {

    @FindBy(xpath = "//span[text()='Admin']")
    public WebElement adminMenu;

    @FindBy(xpath = "//button[normalize-space()='Add']")
    public WebElement addButton;

    @FindBy(xpath = "(//div[contains(@class,'oxd-select-text-input')])[1]")
    public WebElement userRoleDropdown;

    @FindBy(xpath = "//div[@role='option']//span[text()='ESS']")
    public WebElement essOption;

    @FindBy(xpath = "//input[@placeholder='Type for hints...']")
    public WebElement employeeNameField;

    @FindBy(xpath = "//div[@role='option']//span[normalize-space()='Automation Hamid']")
    public WebElement firstEmployeeOption;

    @FindBy(xpath = "(//div[contains(@class,'oxd-select-text-input')])[2]")
    public WebElement statusDropdown;

    @FindBy(xpath = "//div[@role='option']//span[text()='Enabled']")
    public WebElement enabledOption;

    @FindBy(xpath = "(//input[@class='oxd-input oxd-input--active'])[2]")
    public WebElement usernameField;

    @FindBy(xpath = "(//input[@type='password'])[1]")
    public WebElement passwordField;

    @FindBy(xpath = "(//input[@type='password'])[2]")
    public WebElement confirmPasswordField;

    @FindBy(xpath = "//button[@type='submit']")
    public WebElement saveButton;

    @FindBy(xpath = "//h5[normalize-space()='System Users']")
    public WebElement systemUsersHeader;
}