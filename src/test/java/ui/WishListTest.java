package ui;

import base.BaseTest;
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
        wishListPage.selectProduct();

        ProductPage productPage = new ProductPage(driver);
        String expectedName = productPage.getProductName();
        String expectedPrice = productPage.getProductPrice();

        productPage.goToWishList();

        SoftAssert softAssert = new SoftAssert();
        softAssert.assertEquals(wishListPage.getWishlistProductName(),expectedName,
                "Wishlist product name must match");
        softAssert.assertEquals(wishListPage.getWishlistProductPrice(),expectedPrice,
                "Wishlist product price must match");
        softAssert.assertAll();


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
        wishListPage.selectProduct();

        ProductPage productPage = new ProductPage(driver);
        productPage.goToWishList();

        wishListPage.deleteProductFromWishlist();

        SoftAssert softAssert = new SoftAssert();
        softAssert.assertEquals(wishListPage.getLastSuccessMessage(),"My Wishlist");
        softAssert.assertEquals(wishListPage.getDeleteSuccessMessage(),"Success: You have removed an item from your wishlist",
                "Delete success message must be displayed");
        softAssert.assertAll();

    }

}