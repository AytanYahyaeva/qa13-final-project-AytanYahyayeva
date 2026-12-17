package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import utils.TestDataUtil;

public class CheckoutPage extends BasePage{
    private final By newAddress = By.xpath("//input[@id=\"input-shipping-new\"]");
    private final By firstNameInput = By.xpath("//input[@placeholder=\"First Name\"]");
    private final By lastNameInput = By.xpath("//input[@placeholder=\"Last Name\"]");
    private final By companyInput = By.xpath("//input[@placeholder=\"Company\"]");
    private final By address1Input = By.xpath("//input[@id=\"input-shipping-address-1\"]");
    private final By address2Input = By.xpath("//input[@id=\"input-shipping-address-2\"]");
    private final By cityInput = By.xpath("//input[@id=\"input-shipping-city\"]");
    private final By postCodeInput = By.xpath("//input[@id=\"input-shipping-postcode\"]");

    private final By selectCountry = By.xpath("//select[@name=\"country_id\"]");
    private final By selectRegion = By.xpath("//select[@id=\"input-shipping-zone\"]");

    private final By continueBtn = By.xpath("//button[@id=\"button-shipping-address\"]");
    private final By successAlert = By.cssSelector("#alert .alert-success");

    private final By choose1Btn = By.xpath("//button[@id=\"button-shipping-methods\"]");
    private final By flatShippingRadio = By.id("input-shipping-method-flat-flat");
    private final By shippingContinueBtn = By.id("button-shipping-method");
//    private final By successAlert2 = By.cssSelector("#alert .alert-success");

    private final By choose2Btn = By.xpath("//button[@id=\"button-payment-methods\"]");
    private final By flat2ShippingRadio = By.id("input-payment-method-cod-cod");
    private final By shipping2ContinueBtn = By.id("button-payment-method");

    private final By priceProduct = By.xpath("//div[@class=\"h5\"]");
    private final By shippingMethod = By.xpath("//input[@id=\"input-shipping-method\"]");
    private final By totalPrice = By.cssSelector("tfoot td.text-end");

    private final By confirmOrder = By.xpath("//button[@id=\"button-confirm\"]");

    private final By productName = By.xpath("//a[@class=\"mb-1 text-reset text-decoration-none d-block\"]");

    private final By orderTitle = By.cssSelector("#content h1");

    public String getOrderTitle() {
        return getText(orderTitle);
    }

    public CheckoutPage(WebDriver driver) {
        super(driver);
    }
    public void fillAddress(){
        click(newAddress);
        type(firstNameInput, TestDataUtil.FIRST_NAME);
        type(lastNameInput,TestDataUtil.LAST_NAME);
        type(companyInput,TestDataUtil.COMPANY);
        type(address1Input,TestDataUtil.ADDRESS_1);
        type(address2Input,TestDataUtil.ADDRESS_2);
        type(cityInput,TestDataUtil.CITY);
        type(postCodeInput,TestDataUtil.POST_CODE);
        selectByText(selectCountry,TestDataUtil.COUNTRY);
        wait.until(ExpectedConditions.elementToBeClickable(selectRegion));
        selectByText(selectRegion,TestDataUtil.REGION);
        click(continueBtn);
    }
    public void chooseShippingMethod(){
        click(choose1Btn);
        click(flatShippingRadio);
        click(shippingContinueBtn);
        wait.until(ExpectedConditions.textToBePresentInElementLocated(successAlert, "shipping method"));
    }
    public void choosePaymentMethod(){
        click(choose2Btn);
        click(flat2ShippingRadio);
        click(shipping2ContinueBtn);
        wait.until(ExpectedConditions.textToBePresentInElementLocated(successAlert, "payment method"));
    }
    public double getShippingPrice() {
        String text = driver.findElement(shippingMethod).getAttribute("value");
        return Double.parseDouble(text.split("\\$")[1]);
    }

    public double getTotal() {
        String text = getText(totalPrice);
        return Double.parseDouble(text.replace("$", ""));
    }
    public void clickConfirmOrder(){
        click(confirmOrder);
    }
    public String getSuccessMessage() {
        return getText(successAlert);
    }
    public String getProductName(){
        return getText(productName);
    }
    public double getProductPrice() {
        return Double.parseDouble(getText(priceProduct).replace("$", ""));
    }
    public boolean isMessageShown(String text) {
        return wait.until(ExpectedConditions.textToBePresentInElementLocated(successAlert, text));
    }
}
