package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;

public class SignUpPage extends BasePage {
    private final By firstNameInput = By.cssSelector("#form-register #input-firstname");
    private final By lastNameInput = By.cssSelector("#form-register #input-lastname");
    private final By emailInput = By.cssSelector("#form-register #input-email");
    private final By passwordInput = By.cssSelector("#form-register #input-password");
    private final By privacyPolicy = By.cssSelector("#form-register input[name='agree']");
    private final By continueBtn = By.xpath("//button[@class=\"btn btn-primary\"]");
    private final By successMessage = By.cssSelector("#content h1");

    public SignUpPage(WebDriver driver) {
        super(driver);
    }

    public void registerUser(String firstName, String lastName, String email, String password) {
        type(firstNameInput, firstName);
        type(lastNameInput, lastName);
        type(emailInput, email);
        type(passwordInput, password);
        check(privacyPolicy);
        click(continueBtn);
    }

    public String getSuccessMessage() {
        wait.until(ExpectedConditions.not(
                ExpectedConditions.textToBe(successMessage, "Register Account")));
        return getText(successMessage);
    }
    }
