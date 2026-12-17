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
        signUpPage.registerUser(TestDataUtil.FIRST_NAME, TestDataUtil.LAST_NAME,
                email, TestDataUtil.REG_PASSWORD);

        Assert.assertEquals(signUpPage.getSuccessMessage(), "Your Account Has Been Created!",
                "Success message must be displayed after registration");

    }
}