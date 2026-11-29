package ui;

import base.BaseTest;
import org.testng.Assert;
import org.testng.annotations.Test;
import pages.HomePage;
import pages.SignUpPage;
import utils.TestDataUtil;

public class SignUpTest extends BaseTest {
    @Test(groups = {"ui","smoke"})
    public void UserRegisteredSuccessfully(){
        String email = TestDataUtil.generateUniqueEmail();

        SignUpPage signUpPage = new HomePage(driver).goToSignUpPage();
        signUpPage.registerUser("Aytan","Yahyayeva",email,"Ayt1122");

        Assert.assertEquals(signUpPage.getSuccessMessage(),"Your registration completed");
    }
}
