package tests;

import org.testng.Assert;
import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;

import base.BaseTest;
import pageObject.HomePage;
import pageObject.LoginSignupPage;
import pageObject.RegisterUser;

public class TestLoginUserWithCorrectEmailPassword extends BaseTest{
	@Test
	public void verifyLogin() {
		SoftAssert sa = new SoftAssert();
		HomePage hp=new HomePage(driver);
		Assert.assertTrue(hp.isHomePageDisplayed(),"Home page is not visible");
		hp.topSignupLogin();
		LoginSignupPage lsp=new LoginSignupPage(driver);
		Assert.assertTrue(lsp.isLoginUserTxtDisplayed(),"Login to your account is not visible");
		lsp.userLoginEmail("vkshrinet@gmail.com");
		lsp.userLoginPass("test");
		lsp.userLoginbtn();
		RegisterUser ru = new RegisterUser(driver);
		sa.assertTrue(ru.signupUserLoggedIn("test"), "User is not visible");
		//ru.signupDeleteAccount();
        //sa.assertTrue(ru.signupDeleteTxtVerifiy(), "Delete account is not visible");
	}
	
}
