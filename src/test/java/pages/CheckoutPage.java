package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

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
    private final By selectRegion = By.xpath("//select[@id=\"input-shipping-country\"]");

    private final By continueBtn = By.xpath("//button[@id=\"button-shipping-address\"]");
    private final By successAlert = By.cssSelector("#alert .alert-success");

    private final By choose1Btn = By.xpath("//button[@id=\"button-shipping-methods\"]");
    private final By flatShippingRadio = By.id("input-shipping-method-flat-flat");
    private final By shippingContinueBtn = By.id("button-shipping-method");
//    private final By successAlert2 = By.cssSelector("#alert .alert-success");

    private final By choose2Btn = By.xpath("//button[@id=\"button-payment-methods\"]");
    private final By flat2ShippingRadio = By.id("input-payment-method-cod-cod");
    private final By shipping2ContinueBtn = By.id("button-payment-method");


    public CheckoutPage(WebDriver driver) {
        super(driver);
    }
}
