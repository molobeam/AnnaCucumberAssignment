package stepsDefinitions;

import PageObjects.RegisterUser;
import io.cucumber.java.en.*;
import org.openqa.selenium.Alert;
import org.testng.Assert;
import utils.Base;
import utils.ScenarioContext;
import utils.TestDataGenerator;

public class RegisterUserSteps extends Base {
    @Given("the practice registration page is open")
    public void the_practice_registration_page_is_open() {

    }
    @When("I click sign on to register link")
    public void i_click_sign_on_to_register_link() {
        registerUser.clickSignOnButton();

    }
    @And("I enter a random first name into the first name field")
    public void i_enter_into_the_first_name_field() {
        String firstName = TestDataGenerator.generateFirstName();
        registerUser.enterFirstName(firstName);


    }
    @And("I enter a random last name into the last name field")
    public void i_enter_into_the_last_name_field() {
        String lastName = TestDataGenerator.generateLastName();
        registerUser.enterLastName(lastName);

    }
    @And("I enter a random email into the email field")
    public void i_enter_into_the_email_field() {
        String email = TestDataGenerator.generateEmail();
        registerUser.enterEmail(email);

    }
    @And("I enter a random password into the password field")
    public void i_enter_into_the_password_field() {
        String password = TestDataGenerator.generatePassword(12);
        ScenarioContext.setPassword(password);
        registerUser.enterPassword(password);

    }
    @And("I enter a random confirm password in the confirm password field")
    public void i_confirm_in_the_confirm_password_field() {
        String confirmPassword = ScenarioContext.getPassword();
        registerUser.enterConfirmPassword(confirmPassword);

    }
    @And("I select {string} from the group field")
    public void i_select_from_the_group_field(String group) throws InterruptedException {
        Thread.sleep(2000);
        registerUser.selectGroup(group);
    }

    @And("I click the Create Account button")
    public void i_click_the_create_account_button() {
        registerUser.clickCreateAccountButton();

    }
    @Then("I should see a confirmation message containing {string}")
    public void i_should_see_a_confirmation_message_containing(String expectedMessage) {

        String actualMessage = registerUser.verifyConfirmationMessage();
        System.out.println("Success message : " + actualMessage);
        Assert.assertTrue(actualMessage.contains(expectedMessage));
    }


}
