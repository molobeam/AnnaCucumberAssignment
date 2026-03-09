package stepsDefinitions;

import io.cucumber.java.en.*;
import org.testng.Assert;
import utils.Base;

public class LoginAsAdminSteps extends Base {


    @Given("the practice login page is open")
    public void the_practice_login_page_is_open() {

    }
    @When("I enter a valid email into the email field {}")
    public void i_enter_a_valid_email_into_the_email_field(String email) {
        loginAsAdmin.enterEmail(email);

    }
    @And("I enter a valid password into the password field {}")
    public void i_enter_a_valid_password_into_the_password_field(String password) {
        loginAsAdmin.enterPassword(password);

    }
    @And("I click the Login button")
    public void i_click_the_login_button() {
        loginAsAdmin.clickLogin();

    }
    @Then("I should see a welcome message containing {string}")
    public void i_should_see_a_welcome_message_containing(String string) {
        String actualValue = loginAsAdmin.getWelcomeMessage();
        System.out.println("Actual login success message: " + actualValue);
        String expectedValue = "Welcome back, admin! \uD83D\uDC4B";
        Assert.assertEquals(actualValue, expectedValue, "Expected message: " + expectedValue + ", but got: " + actualValue);
    }
    @When("I click admin profile to select admin panel")
    public void i_click_admin_profile_to_select_admin_panel() {
        loginAsAdmin.clickAdminButton();

    }
    @When("I click approval tab to view pending user registrations")
    public void i_click_approval_tab_to_view_pending_user_registrations() {
        // Write code here that turns the phrase above into concrete actions
        throw new io.cucumber.java.PendingException();
    }
    @When("I search pending user by email mV0ikC2K@mail.com")
    public void i_search_pending_user_by_email_m_v0ik_c2k_mail_com() {
        // Write code here that turns the phrase above into concrete actions
        throw new io.cucumber.java.PendingException();
    }
    @When("I click approve button to approve the user registration")
    public void i_click_approve_button_to_approve_the_user_registration() {
        // Write code here that turns the phrase above into concrete actions
        throw new io.cucumber.java.PendingException();
    }
    @Then("I should see a success message confirming the user registration approval")
    public void i_should_see_a_success_message_confirming_the_user_registration_approval() {
        // Write code here that turns the phrase above into concrete actions
        throw new io.cucumber.java.PendingException();  }



}
