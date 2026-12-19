package ui;

import base.BaseTest;
import org.testng.Assert;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;
import pages.LoginPage;
import utils.TestDataUtil;

public class LoginTest extends BaseTest {

    @Test(priority = 1,groups = {"ui", "smoke"})
    public void verifyLoginWithValidCredentials() {
        LoginPage loginPage = new LoginPage(driver);
        loginPage.login(TestDataUtil.MAIL,TestDataUtil.PASSWORD);
        SoftAssert softAssert = new SoftAssert();
        softAssert.assertEquals(loginPage.getAccHead(),"My Account",
                "Page title must be My Account");
        softAssert.assertTrue(loginPage.getCurrentUrl().contains("route=account/account"),
                "User must be redirected to My Account page");
        softAssert.assertAll();
    }
    @DataProvider
    public Object [][] invalidLogins(){
        return new Object[][]{
                {TestDataUtil.MAIL, "wrongPass"},
                {"wrong@mail.com", TestDataUtil.PASSWORD},
                {"wrongMail", "wrongPass"}

        };
    }
    @Test(priority = 2,dataProvider = "invalidLogins",groups = {"ui", "regression"})
    public void verifyLoginWithInvalidCredentials(String email,String password){
        LoginPage loginPage = new LoginPage(driver);
        loginPage.login(email,password);
        SoftAssert softAssert = new SoftAssert();
        softAssert.assertEquals(loginPage.getErrorMessage(),
                "Warning: No match for E-Mail Address and/or Password.",
                "Error message must be displayed");
        softAssert.assertTrue(loginPage.getCurrentUrl().contains("route=account/login"),
                "User must stay on the login page");
        softAssert.assertFalse(loginPage.getCurrentUrl().contains("route=account/account"),
                "User must not be redirected to My Account page");
        softAssert.assertAll();
    }

    @Test(priority = 3,groups = {"ui","smoke"})
    public void verifyLogOut(){
        LoginPage loginPage = new LoginPage(driver);
        loginPage.login(TestDataUtil.MAIL, TestDataUtil.PASSWORD);
        loginPage.logOut();

        Assert.assertEquals(loginPage.getLogoutPageTitle(),"Account Logout",
                "Account must be loged out");
    }


}