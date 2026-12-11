package ui;

import base.BaseTest;
import com.sun.source.tree.AssertTree;
import org.openqa.selenium.WebDriver;
import org.testng.Assert;
import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;
import pages.CartPage;
import pages.LoginPage;
import pages.ProductPage;
import pages.SearchPage;
import utils.TestDataUtil;

public class CartTest extends BaseTest {
    @Test (groups = {"ui","regression"})
    public void VerifyProductAddedtoCart(){
        LoginPage loginPage = new LoginPage(driver);
        loginPage.login(TestDataUtil.MAIL, TestDataUtil.PASSWORD);
        loginPage.waitForAccountPage();

        SearchPage searchPage = new SearchPage(driver);
        searchPage.search("ipod");

        ProductPage productPage = new ProductPage(driver);
        productPage.productInfo();

        String expectedName = productPage.getProductName();
        String expectedPrice = productPage.getProductPrice();
        String expectedQuantity = productPage.getProductQuantity();

        productPage.addToCart();

        Assert.assertTrue(productPage.getSuccessMessage()
                        .contains("Success: You have added"),
                "Success message is displayed");

        productPage.gotoCart();

        CartPage cartPage = new CartPage(driver);

        SoftAssert softAssert = new SoftAssert();
        softAssert.assertEquals(cartPage.getName(),expectedName);
        softAssert.assertEquals(cartPage.getPrice(),expectedPrice);
        softAssert.assertEquals(cartPage.getProductQuantity(),expectedQuantity);

        softAssert.assertAll();
    }
}