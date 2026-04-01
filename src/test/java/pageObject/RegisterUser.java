package pageObject;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;

public class RegisterUser extends BasePage {
	public RegisterUser(WebDriver driver){
		super(driver);
	}
	// Locators
	@FindBy(xpath="//h2//b[contains(text(),'Enter Account Information')]")
	WebElement txt_EnterAccountInfo_loc;
	
	@FindBy(xpath="//input[@id='id_gender1']")
	WebElement signupTitle_loc;
	
	@FindBy(xpath="//input[@id='name']")
	WebElement signupName_loc;
	
	@FindBy(xpath="//input[@id='email']")
	WebElement signupEmail_loc;
	
	@FindBy(xpath="//input[@id='password']")
	WebElement signupPassword_loc;
	
	@FindBy(xpath="//select[@id='days']")
	WebElement signupDay_loc;
	
	@FindBy(xpath="//select[@id='months']")
	WebElement signupMonth_loc;
	
	@FindBy(xpath="//select[@id='years']")
	WebElement signupYear_loc;
	
	@FindBy(xpath="//input[@id='newsletter' or @type='checkbox']")
	WebElement signupNewsletter_loc;
	
	@FindBy(xpath="//input[@id='optin']")
	WebElement signupSpecialOffer_loc;
	
	@FindBy(xpath="//input[@id='first_name']")
	WebElement signupFirstName_loc;
	
	@FindBy(xpath="//input[@id='last_name']")
	WebElement signupLastName_loc;
	
	@FindBy(xpath="//input[@id='company']")
	WebElement signupCompany_loc;
	
	@FindBy(xpath="//input[@id='address1']")
	WebElement signupAddress1_loc;
	
	@FindBy(xpath="//input[@id='address2']")
	WebElement signupAddress2_loc;
	
	@FindBy(xpath="//select[@id='country']")
	WebElement signupCountry_loc;
	
	@FindBy(xpath="//input[@id='state']")
	WebElement signupState_loc;
	
	@FindBy(xpath="//input[@id='city']")
	WebElement signupCity_loc;
	
	@FindBy(xpath="//input[@id='zipcode']")
	WebElement signupZip_loc;
	
	@FindBy(xpath="//input[@id='mobile_number']")
	WebElement signupMobile_loc;
	
	@FindBy(xpath="//button[text()='Create Account']")
	WebElement signupCreateAccount_loc;
	
	@FindBy(xpath="//h2/b[text()='Account Created!']")
	WebElement signupAccountCreated_loc;
	
	@FindBy(xpath="//a[contains(text(),'Continue')]")
	WebElement signupContinue_loc;
	
	@FindBy(xpath="//li/a[contains(text(),'Logged in as')]/b")
	WebElement signupLoggedUser_loc;
	
	@FindBy(xpath="//a[contains(text(),' Delete Account')]")
	WebElement signupDeleteAccount_loc;
	
	@FindBy(xpath="//h2/b[text()='Account Deleted!']")
	WebElement signupDeleteTxtVerify;
	
	//Method
	public boolean verifyAccountDisplayed() {
		return wait.until(ExpectedConditions.visibilityOf(txt_EnterAccountInfo_loc)).isDisplayed();
	}
	public void signupTitle() {
		signupTitle_loc.click();
	}
	public void signupName(String name) {
		signupName_loc.sendKeys(name);
	}
	public void signupEmail(String email) {
		signupEmail_loc.sendKeys(email);
	}
	public void signupPwd(String pwd) {
		signupPassword_loc.sendKeys(pwd);
	}
	public void signupDOB(String day, String month, String year) {
		new Select(signupDay_loc).selectByVisibleText(day);
		new Select(signupMonth_loc).selectByVisibleText(month);
		new Select(signupYear_loc).selectByVisibleText(year);
	}
	public void signupNewsletter() {
		signupNewsletter_loc.click();
	}
	public void signupNewsSpecialOffer() {
		signupSpecialOffer_loc.click();
	}
	public void signupPartOne(String fname, String lname, String compnay) {
		signupFirstName_loc.sendKeys(fname);
		signupLastName_loc.sendKeys(lname);
		signupCompany_loc.sendKeys(compnay);
	}
	public void signupPartTwo(String address1, String address2) {
		signupAddress1_loc.sendKeys(address1);
		signupAddress2_loc.sendKeys(address2);
	}
	public void signupCountry(String country) {
		new Select(signupCountry_loc).selectByVisibleText(country);
	}
	public void signupPartThree(String state, String city, String zip, String mobile) {
		signupState_loc.sendKeys(state);
		signupCity_loc.sendKeys(city);
		signupZip_loc.sendKeys(zip);
		signupMobile_loc.sendKeys(mobile);
	}
	public void btn_createAccount() {
		wait.until(ExpectedConditions.elementToBeClickable(signupCreateAccount_loc)).click();
		
	}
	public boolean signupAccountVerified() {
		return wait.until(ExpectedConditions.visibilityOf(signupAccountCreated_loc)).isDisplayed();
	}
	public void signupContinue() {
		wait.until(ExpectedConditions.elementToBeClickable(signupContinue_loc)).click();
	}
	public boolean signupUserLoggedIn(String expectedName) {
		wait.until(ExpectedConditions.visibilityOf(signupLoggedUser_loc));
	    return signupLoggedUser_loc.getText().contains(expectedName);
	}
	public void signupDeleteAccount() {
		signupDeleteAccount_loc.click();
	}
	public boolean signupDeleteTxtVerifiy() {
		return wait.until(ExpectedConditions.visibilityOf(signupDeleteTxtVerify)).isDisplayed();
	}
	
}
