package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;

public class CartPage extends BasePage {
    private final By actualQuantity = By.cssSelector("#content input[name^='quantity']");
    private final By actualPrice = By.xpath("//div[@id='content']//table//tbody/tr[1]/td[4]");
    private final By actualProductName = By.xpath("//div[@id='content']//table//tbody/tr[1]/td[2]/a");
    private final By removeBtn = By.xpath("//a[@aria-label=\"Remove\"]");


    private final By checkoutBtn = By.xpath("//a[text()='Checkout']");

    public CartPage(WebDriver driver) {
        super(driver);
    }
    public String getProductQuantity() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(actualQuantity))
                .getAttribute("value");
    }

    public String getPrice(){
        return getText(actualPrice);
    }
    public String getName(){
        return getText(actualProductName);
    }
    public void gotoCheckout(){
        click(checkoutBtn);
    }
    public void removeProduct(){
        if (!driver.findElements(removeBtn).isEmpty()) {
            click(removeBtn);
            wait.until(ExpectedConditions.invisibilityOfElementLocated(removeBtn));
        }
    }
}