package ui;

import base.BaseTest;
import org.testng.Assert;
import org.testng.annotations.Test;
import pages.LoginPage;
import pages.NewsletterPage;
import utils.TestDataUtil;

public class NewsletterTest extends BaseTest {

    @Test(groups = {"ui", "regression"})
    public void verifyNewsletterSubscription() {
        LoginPage loginPage = new LoginPage(driver);
        loginPage.login(TestDataUtil.MAIL, TestDataUtil.PASSWORD);
        loginPage.waitForAccountPage();
        String accountTitle = loginPage.getPageTitle();

        NewsletterPage newsletterPage = new NewsletterPage(driver);
        newsletterPage.open();
        String newsletterTitle = newsletterPage.getPageTitle();
        Assert.assertNotEquals(newsletterTitle, accountTitle);

        boolean subscribed = newsletterPage.isSubscribed();

        if (!subscribed) {
            newsletterPage.setSubscription(true);
        } else {
            Assert.assertTrue(newsletterPage.isSubscribed());
        }

        newsletterPage.clickContinue();
        Assert.assertTrue(newsletterPage.getSuccessText().contains("Success"));

        newsletterPage.goToMyAccount();
        Assert.assertEquals(newsletterPage.getPageTitle(), accountTitle);

        newsletterPage.goBack();
        newsletterPage.waitForUrlContains("account/newsletter");
        Assert.assertEquals(newsletterPage.getPageTitle(), newsletterTitle);
        Assert.assertTrue(newsletterPage.isSubscribed());

        newsletterPage.goForward();
        newsletterPage.waitForUrlContains("account/account");
        Assert.assertEquals(newsletterPage.getPageTitle(), accountTitle);
    }
}