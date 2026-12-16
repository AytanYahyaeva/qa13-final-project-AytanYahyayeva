package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class WishListPage extends BasePage{
    private By selectProduct = By.xpath("//a[text()='iPod Shuffle']");
    private By wishlistProductNames = By.cssSelector("#wishlist tbody tr td:nth-child(2) a");
    private By wishlistProductPrice = By.xpath("//div[@class=\"price\"]");
    private By removeBtn = By.cssSelector("#wishlist a.btn-danger");
    private By continueBtn = By.xpath("//a[contains(text(),'Continue')]");
    private By deleteSuccessAlert = By.cssSelector("#alert .alert-success");

    private By TextMyWishlist = By.xpath("//h1[contains(text(),'My Wishlist')]");

    public WishListPage(WebDriver driver) {
        super(driver);
    }
    public void SelectProduct(){
        click(selectProduct);
    }
    public void deleteProductFromWishlist(){
        click(removeBtn);
    }
    public String getDeleteSuccessMessage(){
        return getText(deleteSuccessAlert);
    }
    public String getLastSuccessMessage(){
        return getText(TextMyWishlist);
    }
    public String getWishlistProductName(){
        return getText(wishlistProductNames);
    }
    public String getWishlistProductPrice(){
        return getText(wishlistProductPrice);
    }
}