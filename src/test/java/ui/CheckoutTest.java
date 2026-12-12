package ui;

import base.BaseTest;
import org.testng.Assert;
import org.testng.annotations.Test;
import pages.*;
import utils.TestDataUtil;

public class CheckoutTest extends BaseTest {
    @Test (groups = {"ui","regression"})
    public void confirmOrder(){
        LoginPage loginPage = new LoginPage(driver);
        loginPage.login(TestDataUtil.MAIL, TestDataUtil.PASSWORD);
        loginPage.waitForAccountPage();

        SearchPage searchPage = new SearchPage(driver);
        searchPage.search("ipod");

        ProductPage productPage = new ProductPage(driver);
        productPage.productInfo();
        String expectedName = productPage.getProductName();
        productPage.addToCart();
        productPage.gotoCart();

        CartPage cartPage = new CartPage(driver);
        cartPage.gotoCheckout();

        CheckoutPage checkoutPage = new CheckoutPage(driver);

        Assert.assertTrue(checkoutPage.getProductName().contains(expectedName));

        checkoutPage.fillAddress();
        Assert.assertEquals(checkoutPage.getSuccessMessage(), "Success: You have changed shipping address!");

        checkoutPage.chooseShippingMethod();
        Assert.assertEquals(checkoutPage.getSuccessMessage(), "Success: You have changed shipping method!");

        checkoutPage.choosePaymentMethod();
        Assert.assertEquals(checkoutPage.getSuccessMessage(), "Success: You have changed payment method!");

        Assert.assertEquals(checkoutPage.getTotal(),
                checkoutPage.getProductPrice() + checkoutPage.getShippingPrice());

        checkoutPage.clickConfirmOrder();
        Assert.assertEquals(checkoutPage.getOrderTitle(), "Your order has been placed!");
    }
}
