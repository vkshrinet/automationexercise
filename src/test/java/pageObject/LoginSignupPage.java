package pageObject;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.ui.ExpectedConditions;

public class LoginSignupPage extends BasePage {

	public LoginSignupPage(WebDriver driver) {
		super(driver);
		
	}
	// Locators
	@FindBy(xpath="//h2[contains(text(),'Login to your account')]")
	WebElement txtLoginUser_loc;
	
	@FindBy(xpath="//input[@data-qa='login-email']")
	WebElement userLoginEmail_loc;
	
	@FindBy(xpath="//input[@data-qa='login-password']")
	WebElement userLoginPass_loc;
	
	@FindBy(xpath="//button[@data-qa='login-button' and (contains(text(),'Login'))]")
	WebElement userLoginbtn_loc;
	
	@FindBy(xpath="//h2[contains(text(),'New User Signup!')]")
	WebElement newUserSignup_loc;
	
	@FindBy(xpath="//button[contains(text(),'Signup')]")
	WebElement btn_Signup_loc;
	
	@FindBy(xpath="//input[@data-qa='signup-name']")
	WebElement inputSignupName_loc;
	
	@FindBy(xpath="//input[@data-qa='signup-email']")
	WebElement inputSignupEmail_loc;
	
	//Methods
	public boolean isLoginUserTxtDisplayed() {
		return wait.until(ExpectedConditions.visibilityOf(txtLoginUser_loc)).isDisplayed();
	}
	
	public void userLoginEmail(String loginEmail) {
		userLoginEmail_loc.sendKeys(loginEmail);
	}
	
	public void userLoginPass(String loginPass) {
		userLoginPass_loc.sendKeys(loginPass);
	}
	
	public void userLoginbtn() {
		userLoginbtn_loc.click();
	}
	
	public boolean isNewUserTxtDisplayed() {
		return wait.until(ExpectedConditions.visibilityOf(newUserSignup_loc)).isDisplayed();
	}
	public void setSignupName(String signupName) {
		inputSignupName_loc.sendKeys(signupName);
	}
	public void setSignupEmail(String signupEamil) {
		inputSignupEmail_loc.sendKeys(signupEamil);
	}
	public void clickSignup() {
		btn_Signup_loc.click();
	}

}
