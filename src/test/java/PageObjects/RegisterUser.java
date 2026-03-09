package PageObjects;

import org.openqa.selenium.Alert;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;

import java.time.Duration;

public class RegisterUser {

    WebDriver driver;
    WebDriverWait wait;

    @FindBy(id = "signup-toggle")
    WebElement signOnButtonId;

    @FindBy(id = "register-firstName")
    WebElement firstNameFieldId;

    @FindBy(id = "register-lastName")
    WebElement lastNameFieldId;

    @FindBy(id = "register-email")
    WebElement emailFieldId;

    @FindBy(id = "register-password")
    WebElement passwordFieldId;

    @FindBy(id = "register-confirmPassword")
    WebElement confirmPasswordFieldId;

    @FindBy(id = "register-group")
    WebElement selectGroupDropdownId;

    @FindBy(id = "register-submit")
    WebElement createAccountButtonId;

    public RegisterUser(WebDriver driver) {
        this.driver = driver;
        PageFactory.initElements(driver, this);
        wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    public void clickSignOnButton() {
        wait.until(ExpectedConditions.visibilityOf(signOnButtonId));
        signOnButtonId.click();
    }

    public void enterFirstName(String firstName) {
        wait.until(ExpectedConditions.visibilityOf(firstNameFieldId));
        firstNameFieldId.sendKeys(firstName);
    }

    public void enterLastName(String lastName) {
        lastNameFieldId.sendKeys(lastName);
    }

    public void enterEmail(String email) {
        emailFieldId.sendKeys(email);
    }

    public void enterPassword(String password) {
        passwordFieldId.sendKeys(password);
    }

    public void enterConfirmPassword(String confirmPassword) {
        confirmPasswordFieldId.sendKeys(confirmPassword);
    }

    public void selectGroup(String group) throws InterruptedException {
        Thread.sleep(2000);
        wait.until(ExpectedConditions.visibilityOf(selectGroupDropdownId));
        Select select = new Select(selectGroupDropdownId);
        select.selectByVisibleText(group);
    }

    public void clickCreateAccountButton() {
        createAccountButtonId.click();
    }

    public String verifyConfirmationMessage() {

        Alert alert = wait.until(ExpectedConditions.alertIsPresent());

        String alertText = alert.getText();

        alert.accept();

        return alertText;
    }

}