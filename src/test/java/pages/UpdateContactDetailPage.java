package pages;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class UpdateContactDetailPage extends BasePage {

    @FindBy(xpath = "//span[normalize-space()='My Info']")
    public WebElement myInfoMenu;

    @FindBy(xpath = "//a[normalize-space()='Contact Details']")
    public WebElement contactDetailsTab;

    @FindBy(xpath = "//label[normalize-space()='Street 1']/parent::div/following-sibling::div/input")
    public WebElement street1Field;

    @FindBy(xpath = "//label[normalize-space()='Street 2']/parent::div/following-sibling::div/input")
    public WebElement street2Field;

    @FindBy(xpath = "//label[normalize-space()='City']/parent::div/following-sibling::div/input")
    public WebElement cityField;

    @FindBy(xpath = "//label[normalize-space()='State/Province']/parent::div/following-sibling::div/input")
    public WebElement stateField;

    @FindBy(xpath = "//label[normalize-space()='Zip/Postal Code']/parent::div/following-sibling::div/input")
    public WebElement zipCodeField;

    @FindBy(xpath = "//label[normalize-space()='Country']/parent::div/following-sibling::div//div[contains(@class,'oxd-select-text')]")
    public WebElement countryDropdown;

    @FindBy(xpath = "//div[@role='option']//span[normalize-space()='United States']")
    public WebElement unitedStatesOption;

    @FindBy(xpath = "//label[normalize-space()='Home']/parent::div/following-sibling::div/input")
    public WebElement homePhoneField;

    @FindBy(xpath = "//label[normalize-space()='Mobile']/parent::div/following-sibling::div/input")
    public WebElement mobilePhoneField;

    @FindBy(xpath = "//label[normalize-space()='Work']/parent::div/following-sibling::div/input")
    public WebElement workPhoneField;

    @FindBy(xpath = "//label[normalize-space()='Work Email']/parent::div/following-sibling::div/input")
    public WebElement workEmailField;

    @FindBy(xpath = "//label[normalize-space()='Other Email']/parent::div/following-sibling::div/input")
    public WebElement otherEmailField;

    @FindBy(xpath = "//button[@type='submit']")
    public WebElement saveButton;

    @FindBy(xpath = "//h6[normalize-space()='Contact Details']")
    public WebElement contactDetailsHeader;
}