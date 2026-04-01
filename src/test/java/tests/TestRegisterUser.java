package tests;

import org.testng.Assert;
import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;

import base.BaseTest;
import pageObject.HomePage;
import pageObject.LoginSignupPage;
import pageObject.RegisterUser;

public class TestRegisterUser extends BaseTest {
	@Test
	public void registerUser() {
		SoftAssert sa = new SoftAssert(); // ✅ create object

        HomePage hp = new HomePage(driver);
        Assert.assertTrue(hp.isHomePageDisplayed(),"Home page is not visible");
        //sa.assertTrue(hp.isHomePageDisplayed(), "Home page is not visible");

        hp.topSignupLogin();

        LoginSignupPage lsp = new LoginSignupPage(driver);
        sa.assertTrue(lsp.isNewUserTxtDisplayed(), "New user signup is not visible");

        lsp.setSignupName("test");
        lsp.setSignupEmail("vkshrinet@gmail.com");
        lsp.clickSignup();

        RegisterUser ru = new RegisterUser(driver);
        sa.assertTrue(ru.verifyAccountDisplayed(), "Enter account information is not visible");

        ru.signupTitle();
        ru.signupPwd("test");
        ru.signupDOB("10", "April", "1995");
        ru.signupNewsletter();
        ru.signupNewsSpecialOffer();

        ru.signupPartOne("Test", "sharma", "ABC");
        ru.signupPartTwo("Sector 35, Noida-201304", "Near ABC School");
        ru.signupCountry("India");
        ru.signupPartThree("Uttar Pradesh", "Noida", "201301", "9818181818");

        ru.btn_createAccount();

        sa.assertTrue(ru.signupAccountVerified(), "Account created is not visible");

        ru.signupContinue();

        sa.assertTrue(ru.signupUserLoggedIn("test"), "User is not visible");

        ru.signupDeleteAccount();

        sa.assertTrue(ru.signupDeleteTxtVerifiy(), "Delete account is not visible");

        sa.assertAll(); // ❗ VERY IMPORTANT
	}
}
