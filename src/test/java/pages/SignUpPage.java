package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;

public class SignUpPage extends BasePage {
    private final By firstNameInput = By.id("input-firstname");
    private final By lastNameInput = By.id("input-lastname");
    private final By emailInput = By.id("input-email");
    private final By passwordInput = By.id("input-password");
    private final By privacyPolicy = By.cssSelector("#form-register input[name='agree']");
    private final By continueBtn = By.xpath("//button[@class=\"btn btn-primary\"]");
    private final By successMessage = By.cssSelector("#content h1");
    private final By continueLink = By.cssSelector("#content a.btn.btn-primary");

    public void clickContinue() {
        click(continueLink);
    }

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
