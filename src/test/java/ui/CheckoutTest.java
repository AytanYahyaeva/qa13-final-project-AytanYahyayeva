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

        ProductPage productPage = new ProductPage(driver);
        productPage.gotoCart();
        CartPage cartPage = new CartPage(driver);
        cartPage.removeProduct();

        SearchPage searchPage = new SearchPage(driver);
        searchPage.search("ipod");

        productPage.productInfo();
        String expectedName = productPage.getProductName();
        productPage.addToCart();
        productPage.gotoCart();

        cartPage.gotoCheckout();

        CheckoutPage checkoutPage = new CheckoutPage(driver);

        Assert.assertTrue(checkoutPage.getProductName().contains(expectedName),
                "Product name on checkout page must match the added product");

        checkoutPage.fillAddress();
        Assert.assertEquals(checkoutPage.getSuccessMessage(), "Success: You have changed shipping address!",
                "Shipping address success message must be displayed");

        checkoutPage.chooseShippingMethod();
        Assert.assertEquals(checkoutPage.getSuccessMessage(), "Success: You have changed shipping method!",
                "Shipping method success message must be displayed");

        checkoutPage.choosePaymentMethod();
        Assert.assertEquals(checkoutPage.getSuccessMessage(), "Success: You have changed payment method!",
                "Payment method success message must be displayed");

        Assert.assertEquals(checkoutPage.getTotal(),
                checkoutPage.getProductPrice() + checkoutPage.getShippingPrice(),
                "Total must equal product price plus shipping price");

        checkoutPage.clickConfirmOrder();
        Assert.assertEquals(checkoutPage.getOrderTitle(), "Your order has been placed!",
                "Order must be placed successfully");
    }
}
