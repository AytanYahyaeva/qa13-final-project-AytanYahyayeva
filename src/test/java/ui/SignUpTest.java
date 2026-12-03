package ui;

import base.BaseTest;
import org.testng.Assert;
import org.testng.annotations.Test;
import pages.SignUpPage;
import utils.TestDataUtil;

public class SignUpTest extends BaseTest {
    @Test(groups = {"ui", "smoke"})
    public void userRegisteredSuccessfully() {
        String email = TestDataUtil.generateUniqueEmail();

        SignUpPage signUpPage = new SignUpPage(driver);
        signUpPage.registerUser("Aytan", "Yahyayeva", email, "Ayt1122");

        Assert.assertEquals(signUpPage.getSuccessMessage(), "Your Account Has Been Created!");

        signUpPage.clickContinue();
    }
}