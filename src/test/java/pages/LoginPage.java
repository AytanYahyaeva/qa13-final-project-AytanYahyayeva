package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;

public class LoginPage extends BasePage {

    private final By loginSideLink = By.cssSelector("#column-right a[href*='route=account/login']");
    private final By emailInput = By.id("input-email");
    private final By passwordInput = By.id("input-password");
    private final By loginBtn = By.xpath("//button[@class=\"btn btn-primary\"]");
    private final By myAcc = By.xpath("//h2[@class=\"card-header h5\"]");
    private final By errorMessage = By.cssSelector("#alert .alert-danger");
    private final By logoutBtn = By.xpath("//a[@href=\"https://ecommerce-playground.lambdatest.io?route=account/logout&language=en-gb\"]");
    private final By pageHead = By.cssSelector(".page-title");

    public LoginPage(WebDriver driver) {
        super(driver);
    }
    public void login(String email,String password){
        click(loginSideLink);
        type(emailInput,email);
        type(passwordInput,password);
        click(loginBtn);
    }
    public String getAccHead(){
        return getText(myAcc);
    }
    public String getErrorMesage(){
        return getText(errorMessage);
    }

    public void logOut(){
        click(logoutBtn);
    }
    public String getLogout(){
        return getText(pageHead);
    }
    public void waitForAccountPage() {
        wait.until(ExpectedConditions.urlContains("route=account/account"));
    }
}