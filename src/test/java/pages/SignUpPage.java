package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class SignUpPage extends BasePage {
    private final By femaleRadioBtn = By.id("gender-female");
    private final By firstNameInput = By.id("FirstName");
    private final By lastNameInput = By.id("LastName");
    private final By emailInput = By.id("Email");
    private final By companyName = By.id("Company");
    private final By passwordInput = By.id("Password");
    private final By confirmPasswordInput = By.id("ConfirmPassword");
    private final By registerBtn = By.id("register-button");
    private final By successMessage = By.cssSelector("div.result");

    public SignUpPage(WebDriver driver) {
        super(driver);
    }

    public void registerUser(String firstName, String lastName, String email, String password) {
        click(femaleRadioBtn);
        type(firstNameInput, firstName);
        type(lastNameInput, lastName);
        type(emailInput, email);
        type(passwordInput, password);
        type(confirmPasswordInput, password);
        click(registerBtn);
    }

    public String getSuccessMessage() {
        return getText(successMessage);
    }
}
