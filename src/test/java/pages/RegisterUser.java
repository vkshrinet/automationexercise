package pages;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.testng.Assert;
import org.testng.annotations.Test;

import base.BaseTest;

public class RegisterUser extends BaseTest {

    @Test
    public void testRegisterUser() {
        test = extent.createTest("Register User Test", "Automates the user signup, login, and delete flow");

        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
        test.info("Verifying home page title");
        Assert.assertTrue(driver.getTitle().contains("Automation Exercise"), "Home page not visible");

        test.info("Clicking on Signup/Login button");
        driver.findElement(By.xpath("//a[contains(text(),'Signup')]")).click();

        test.info("Verifying 'New User Signup' section");
        WebElement newUserSignup = driver.findElement(By.xpath("//h2[contains(text(),'New User Signup!')]"));
        Assert.assertTrue(newUserSignup.isDisplayed(), "'New User Signup!' not visible");

        test.info("Filling signup form");
        driver.findElement(By.xpath("//input[@name='name']")).sendKeys("Vivektest");
        driver.findElement(By.xpath("//input[@data-qa='signup-email']")).sendKeys("vivek" + System.currentTimeMillis() + "@test.com");
        driver.findElement(By.xpath("//button[@data-qa='signup-button']")).click();

        test.info("Filling account information");
        WebElement enterInfo = driver.findElement(By.xpath("//b[contains(text(),'Enter Account Information')]"));
        Assert.assertTrue(enterInfo.isDisplayed(), "'ENTER ACCOUNT INFORMATION' not visible");

        driver.findElement(By.id("id_gender1")).click();
        driver.findElement(By.id("password")).sendKeys("Test@123");
        driver.findElement(By.id("days")).sendKeys("10");
        driver.findElement(By.id("months")).sendKeys("May");
        driver.findElement(By.id("years")).sendKeys("1995");
        driver.findElement(By.name("newsletter")).click();
        driver.findElement(By.name("optin")).click();

        driver.findElement(By.id("first_name")).sendKeys("Vivek");
        driver.findElement(By.id("last_name")).sendKeys("Singh");
        driver.findElement(By.id("company")).sendKeys("Interra");
        driver.findElement(By.id("address1")).sendKeys("Sector 62");
        driver.findElement(By.id("address2")).sendKeys("Uttar Pradesh");
        driver.findElement(By.id("country")).sendKeys("India");
        driver.findElement(By.id("state")).sendKeys("UP");
        driver.findElement(By.id("city")).sendKeys("Noida");
        driver.findElement(By.id("zipcode")).sendKeys("201301");
        driver.findElement(By.id("mobile_number")).sendKeys("9999999999");

        test.info("Creating the account");
        driver.findElement(By.xpath("//button[contains(text(),'Create Account')]")).click();

        WebElement accountCreated = driver.findElement(By.xpath("//b[text()='Account Created!']"));
        Assert.assertTrue(accountCreated.isDisplayed(), "'ACCOUNT CREATED!' not visible");
        test.pass("Account created successfully!");

        driver.findElement(By.xpath("//a[contains(text(),'Continue')]")).click();
        WebElement loggedInUser = driver.findElement(By.xpath("//a[contains(text(),'Logged in as')]"));
        Assert.assertTrue(loggedInUser.isDisplayed(), "'Logged in as username' not visible");
        test.pass("User logged in successfully!");

        driver.findElement(By.xpath("//a[contains(text(),'Delete Account')]")).click();
        WebElement accountDeleted = driver.findElement(By.xpath("//b[text()='Account Deleted!']"));
        Assert.assertTrue(accountDeleted.isDisplayed(), "'ACCOUNT DELETED!' not visible");
        test.pass("Account deleted successfully!");
    }
}
