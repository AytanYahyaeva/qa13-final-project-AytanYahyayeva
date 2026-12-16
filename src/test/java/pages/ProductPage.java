package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;

public class ProductPage extends BasePage{
    private final By secondProduct = By.xpath("//a[text()='iPod Shuffle']");
    private final By secondProductImage = By.cssSelector("img[title='iPod Shuffle']");
    private final By addToCartBtn = By.cssSelector(".btn.btn-primary.btn-lg.btn-block");
    private final By expectedQuantity = By.id("input-quantity");
    private final By expectedPrice = By.className("price-new");
    private final By expectedProductName = By.xpath("//h1[text()=\"iPod Shuffle\"]");

    private final By cart = By.cssSelector("i.fas.fa-shopping-cart");
    private final By successMessage = By.cssSelector("#alert .alert-success");

    private final By wishListBtn = By.xpath("//button[@aria-label=\"Add to Wish List\"]");
    private By goToList = By.xpath("//a[@class=\"btn btn-secondary\"]");

    private final By goTowishList = By.cssSelector("a.list-group-item[href*='account/wishlist']");
    private final By succesMessageWishlist = By.xpath("//div[@class=\"toast-body\"]");


    public ProductPage(WebDriver driver) {
        super(driver);
    }
    public void productInfo(){
        hover(secondProductImage);
        click(secondProduct);
    }
    public void addToCart() {
        click(addToCartBtn);
    }
    public String getProductName(){
        return getText(expectedProductName);
    }
    public String getProductQuantity() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(expectedQuantity))
                .getAttribute("value");
    }
    public String getProductPrice(){
        return getText(expectedPrice);
    }
    public String getSuccessMessage() {
        return getText(successMessage);
    }
    public void gotoCart(){
        click(cart);
    }
    public void goToWishList(){
        click(wishListBtn);
        click(goToList);
    }
}