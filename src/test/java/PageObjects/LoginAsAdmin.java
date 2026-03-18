package PageObjects;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class LoginAsAdmin {

    WebDriver driver;
    WebDriverWait wait;

    @FindBy(id = "login-email")
    WebElement emailField;

    @FindBy(id = "login-password")
    WebElement passwordField;

    @FindBy(id = "login-submit")
    WebElement loginButton;

    @FindBy(xpath = "//h2[contains(text(),'Welcome back, ')]")
    WebElement welcomeMessage;
    @FindBy(xpath = "//*[@id=\"app-root\"]/nav/div[1]/div[3]/div/button/span[2]")
    WebElement adminButton;
    @FindBy(xpath = "//div[contains(@class,'nav-dropdown')]//*[contains(text(),'Admin Panel')]")
    WebElement adminPanelLink;
    @FindBy(xpath = "//*[@id=\"app-root\"]/div/div[2]/nav/button[3]")
    WebElement approvalTabButton;
    @FindBy(xpath="//*[@id=\"app-root\"]/div/div[3]/div/div[2]/div/div/input")
    WebElement searchUserEmailField;
    @FindBy(xpath = "//*[@id=\"app-root\"]/div/div[3]/div/div[3]/table/tbody/tr/td[6]/button[1]")
    WebElement approveButtonUser;
    @FindBy (xpath = "//*[@id=\"app-root\"]/div/div[3]/div/div[2]")
    WebElement verifyApprovalSuccessMessage;

    public LoginAsAdmin(WebDriver driver) {
        this.driver = driver;
        PageFactory.initElements(driver, this);
        wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    public void enterEmail(String email) {
        emailField.sendKeys(email);
    }

    public void enterPassword(String password) {
        passwordField.sendKeys(password);
    }

    public void clickLogin() {
        loginButton.click();
    }

    public String getWelcomeMessage() {
        wait.until(ExpectedConditions.visibilityOf(welcomeMessage));
        return welcomeMessage.getText();
    }
    public void clickAdminButton() {
        wait.until(ExpectedConditions.visibilityOf(adminButton));
        adminButton.click();
        //adminPanelLink.click();
    }
    public void clickAdminPanelLink() {
        //wait.until(ExpectedConditions.visibilityOf(adminPanelLink));
        adminPanelLink.click();
    }
    public void clickApprovalTab() {
        //wait.until(ExpectedConditions.visibilityOf(approvalTabButton));
        approvalTabButton.click();
    }
    public void searchUserByEmail(String email) {
        wait.until(ExpectedConditions.visibilityOf(searchUserEmailField));
        searchUserEmailField.sendKeys(email);
    }
    public void clickApproveButton() {
        approveButtonUser.click();
    }

    public String getVerifyApprovalSuccessMessage() {
        wait.until(ExpectedConditions.visibilityOf(verifyApprovalSuccessMessage));
        return verifyApprovalSuccessMessage.getText();
    }
}