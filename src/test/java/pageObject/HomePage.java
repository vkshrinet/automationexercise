package pageObject;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.ui.ExpectedConditions;


public class HomePage extends BasePage {

	public HomePage(WebDriver driver) {
		super(driver);
	}
	// Locators
	@FindBy(xpath="//img[@alt='Website for automation practice']")
	WebElement homeLogo;
	
	@FindBy(xpath="//a[contains(text(),'Signup / Login')]")
	WebElement signUpLogin_loc;
	
	//Method
	public boolean isHomePageDisplayed() {
		return wait.until(ExpectedConditions.visibilityOf(homeLogo)).isDisplayed();
	}
	public void topSignupLogin() {
		signUpLogin_loc.click();
	}

}
