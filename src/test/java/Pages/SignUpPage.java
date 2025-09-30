package Pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class SignUpPage {

    WebDriver driver;

    @FindBy(id = "registration-heading")
    WebElement registration_id;
    @FindBy(id = "register-firstName")
    WebElement firstNameField_id;
    @FindBy(id = "register-lastName")
    WebElement lastNameField_id;
    @FindBy(id = "register-email")
    WebElement emailField_id;
    @FindBy(id = "register-password")
    WebElement passwordField_id;
    @FindBy(id = "register-confirmPassword")
    WebElement confirmPasswordField_id;
    @FindBy(id = "register-submit")
    WebElement registerButton_id;

    public void signUpPage(WebDriver driver) {
        this.driver = driver;
    }
    public void verifySignupPageIsDisplayed() {
        registration_id.isDisplayed();
    }
    public void enterFirstName(String firstName) {
        firstNameField_id.sendKeys(firstName);
    }
    public void enterLastName(String lastName) {
        lastNameField_id.sendKeys(lastName);
    }
    public void enterEmail(String mail) {
        emailField_id.sendKeys(mail);
    }
    public void enterPassword(String password) {
        passwordField_id.sendKeys(password);
    }
    public void enterConfirmPassword(String confirmPassword) {
        confirmPasswordField_id.sendKeys(confirmPassword);
    }
    public void clickRegisterButton() {
        registerButton_id.click();
    }



}
