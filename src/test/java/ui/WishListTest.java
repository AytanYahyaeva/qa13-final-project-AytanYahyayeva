package ui;

import base.BaseTest;
import com.sun.source.tree.AssertTree;
import org.testng.Assert;
import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;
import pages.*;
import utils.TestDataUtil;

public class WishListTest extends BaseTest {
    @Test(groups = {"ui","regression"})
    public void verifyWishListInfo(){
        LoginPage loginPage = new LoginPage(driver);
        loginPage.login(TestDataUtil.MAIL, TestDataUtil.PASSWORD);
        loginPage.waitForAccountPage();

        String keyword = "ipod";
        SearchPage searchPage = new SearchPage(driver);
        searchPage.search(keyword);

        WishListPage wishListPage = new WishListPage(driver);
        wishListPage.SelectProduct();

        ProductPage productPage = new ProductPage(driver);
        String expectedName = productPage.getProductName();
        String expectedPrice = productPage.getProductPrice();
        String expectedQuantity = productPage.getProductQuantity();
        productPage.goToWishList();

        SoftAssert softAssert = new SoftAssert();
        softAssert.assertEquals(wishListPage.getWishlistProductName(),expectedName);
        softAssert.assertEquals(wishListPage.getWishlistProductPrice(),expectedPrice);

    }

    @Test(groups = {"ui","regression"})
    public void verifyDeleteProductfromWishList(){
        LoginPage loginPage = new LoginPage(driver);
        loginPage.login(TestDataUtil.MAIL, TestDataUtil.PASSWORD);
        loginPage.waitForAccountPage();

        String keyword = "ipod";
        SearchPage searchPage = new SearchPage(driver);
        searchPage.search(keyword);

        WishListPage wishListPage = new WishListPage(driver);
        wishListPage.SelectProduct();

        ProductPage productPage = new ProductPage(driver);
        productPage.goToWishList();

        wishListPage.deleteProductFromWishlist();

        Assert.assertEquals(wishListPage.getLastSuccessMessage(),"My Wishlist");
        Assert.assertEquals(wishListPage.getDeleteSuccessMessage(),"Success: You have removed an item from your wishlist");
    }

}