package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class ProductsPage extends BasePage{

    private final By secondProduct = By.xpath("//a[text()='iPod Shuffle']");
    private final By addToCartBtn = By.cssSelector(".btn.btn-primary.btn-lg.btn-block");
    private final By cart = By.cssSelector("i.fas.fa-shopping-cart");
    private final By expectedQuantity = By.id("input-quantity");
    private final By expectedPrice = By.className("price-new");
    private final By expectedProductName = By.tagName("//h1[text()=\"iPod Shuffle\"]");

    private final By actualQuantity = By.xpath("//input[@name=\"quantity\"]");
    private final By actualPrice = By.cssSelector("#shopping-cart tbody td:nth-child(4)");
    private final By actualProductName = By.xpath("expectedProductName");

    private final By checkoutBtn = By.xpath("//a[text()='Checkout']");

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

    private final By choose1Btn = By.xpath("//button[@id=\"button-shipping-methods\"]");
    private final By flatShippingRadio = By.id("input-shipping-method-flat-flat");
    private final By shippingContinueBtn = By.id("button-shipping-method");
    private final By successAlert = By.cssSelector("#alert .alert-success");

    private final By choose2Btn = By.xpath("//button[@id=\"button-payment-methods\"]");
    private final By flat2ShippingRadio = By.id("input-payment-method-cod-cod");
    private final By shipping2ContinueBtn = By.id("button-payment-method");

    private final By confirmOrderBtn = By.xpath("//button[@id=\"button-confirm\"]");

    private final By successMessage = By.xpath("//h1[@class=\"page-title my-3\"]");

    public ProductsPage(WebDriver driver) {
        super(driver);
    }
    public void addProductToCart(){
        click(secondProduct);
        click(addToCartBtn);
        click(cart);
        click(checkoutBtn);
//        type(firstNameInput,name);
//        type(lastNameInput,lastName);
//        type(companyInput,company);
//        type(address1Input,address1);
//        type(address2Input,address2);
//        type(cityInput,city);
//        type(postCodeInput,postCode);

        click(continueBtn);
        click(choose1Btn);
        click(flatShippingRadio);
        click(shippingContinueBtn);
        click(choose2Btn);
        click(flat2ShippingRadio);
        click(shipping2ContinueBtn);
        click(confirmOrderBtn);
    }
    public String getSuccessMessage(){
        return getText(successMessage);
    }
    public String getSuccessAlert(){
        return getText(successAlert);
    }


}