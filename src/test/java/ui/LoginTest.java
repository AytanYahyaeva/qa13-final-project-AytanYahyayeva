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
                {"wrongMail", TestDataUtil.PASSWORD},
                {"wrongMail", "wrongPass"}

        };
    }
    @Test(priority = 2,dataProvider = "invalidLogins",groups = {"ui", "smoke"})
    public void verifyLoginWithInvalidCredentials(String email,String password){
        LoginPage loginPage = new LoginPage(driver);
        loginPage.login(email,password);

        Assert.assertEquals(loginPage.getErrorMesage(),"Warning: No match for E-Mail Address and/or Password.",
                "Error message must be displayed");
    }

    @Test(priority = 3,dependsOnMethods = "verifyLoginWithValidCredentials",groups = {"ui","smoke"})
    public void verifyLogOut(){
        LoginPage loginPage = new LoginPage(driver);
        loginPage.login(TestDataUtil.MAIL, TestDataUtil.PASSWORD);
        loginPage.logOut();

        Assert.assertEquals(loginPage.getLogout(),"Account Logout",
                "Account must be loged out");
    }


}