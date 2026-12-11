package ui;

import base.BaseTest;
import org.openqa.selenium.WebElement;
import org.testng.Assert;
import org.testng.annotations.Test;
import pages.LoginPage;
import pages.SearchPage;
import utils.TestDataUtil;

public class SearchTest extends BaseTest {

    @Test(groups = {"ui", "regression"})
    public void verifyProductSearch() {
        String keyword = "ipod";

        LoginPage loginPage = new LoginPage(driver);
        loginPage.login(TestDataUtil.MAIL, TestDataUtil.PASSWORD);
        loginPage.waitForAccountPage();

        SearchPage searchPage = new SearchPage(driver);
        searchPage.search(keyword);

        for (WebElement product : searchPage.getProducts()) {
            Assert.assertTrue(product.getText().toLowerCase().contains(keyword),
                    "Product name must contain the search keyword");
        }
    }
}
