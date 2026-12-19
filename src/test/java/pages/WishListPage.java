package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class WishListPage extends BasePage{
    private final By selectProduct = By.xpath("//a[text()='iPod Shuffle']");
    private final By wishlistProductNames = By.cssSelector("#wishlist tbody tr td:nth-child(2) a");
    private final By wishlistProductPrice = By.xpath("//div[@class=\"price\"]");
    private final By removeBtn = By.cssSelector("#wishlist a.btn-danger");
    private final By continueBtn = By.xpath("//a[contains(text(),'Continue')]");
    private final By deleteSuccessAlert = By.cssSelector("#alert .alert-success");

    private final By textMyWishlist = By.xpath("//h1[contains(text(),'My Wishlist')]");

    public WishListPage(WebDriver driver) {
        super(driver);
    }
    public void selectProduct(){
        click(selectProduct);
    }
    public void deleteProductFromWishlist(){
        click(removeBtn);
    }
    public String getDeleteSuccessMessage(){
        return getText(deleteSuccessAlert);
    }
    public String getLastSuccessMessage(){
        return getText(textMyWishlist);
    }
    public String getWishlistProductName(){
        return getText(wishlistProductNames);
    }
    public String getWishlistProductPrice(){
        return getText(wishlistProductPrice);
    }
}