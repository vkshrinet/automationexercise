package day24;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class EleventhAutomationTest {

	public static void main(String[] args) {
		WebDriver Driver=new ChromeDriver();
		Driver.get("http://automationexercise.com");
		Driver.manage().window().maximize();
		WebDriverWait wait=new WebDriverWait(Driver, Duration.ofSeconds(10));
		wait.until(ExpectedConditions.titleIs("Automation Exercise"));
		String ExpectedTitle="Automation Exercise";
		String ActualTitle=Driver.getTitle();
		if(ExpectedTitle.equals(ActualTitle)) {
			System.out.println("Verify that home page is visible successfully");
		} else {
			System.out.println("Home page is not visible");
		}
		Driver.findElement(By.xpath("//a[contains(text(),'Cart')]")).click();
		WebElement element = Driver.findElement(By.xpath("//h2[contains(text(),'Subscription')]")); // Or any other locator
		JavascriptExecutor js = (JavascriptExecutor) Driver;
		js.executeScript("arguments[0].scrollIntoView();", element);
		if(element.isDisplayed()) {
			System.out.println("Subscription text verified");
		} else {
			System.out.println("Not verified");
		}
		Driver.findElement(By.xpath("//input[@id='susbscribe_email']")).sendKeys("abc@gmail.com");
		Driver.findElement(By.xpath("//button[@id='subscribe']")).click();
		boolean message=Driver.findElement(By.xpath("//div[contains(text(),'You have been successfully subscribed!')]")).isDisplayed();
		if (message) {
			System.out.println("You have been successfully subscribed!");
		} else {
			System.out.println("Not subscribed!");
		}
		Driver.quit();

	}

}
