package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;

public class NewsletterPage extends BasePage{
    private final By newsletterBtn = By.linkText("Newsletter");
    private final By accountLink = By.cssSelector("#column-right a[href*='route=account/account']");
    private final By subscribeToggle = By.id("input-newsletter");
    private final By continueBtn = By.cssSelector("button.btn.btn-primary");
    private final By successAlert = By.cssSelector("#alert .alert-success");

    public NewsletterPage(WebDriver driver) {
        super(driver);
    }
    public void open() {
        click(newsletterBtn);
        waitForUrlContains("account/newsletter");
    }

    public void goToMyAccount() {
        click(accountLink);
        waitForUrlContains("account/account");
    }

    public boolean isSubscribed() {
        return wait.until(ExpectedConditions.presenceOfElementLocated(subscribeToggle)).isSelected();
    }

    public void setSubscription(boolean subscribe) {
        if (isSubscribed() != subscribe) {
            click(subscribeToggle);
        }
    }

    public void clickContinue() {
        click(continueBtn);
    }

    public String getSuccessText() {
        return getText(successAlert);
    }
}
