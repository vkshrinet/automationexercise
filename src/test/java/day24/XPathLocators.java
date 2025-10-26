package day24;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class XPathLocators {

	public static void main(String[] args) {

		WebDriver driver=new ChromeDriver();
		driver.get("https://www.flipkart.com/");
		driver.manage().window().maximize();
		
		// Xpath with the single attribute
		boolean logo=driver.findElement(By.xpath("//img[@title='Flipkart']")).isDisplayed();
		System.out.println("Logo Displayed "+logo);
		
		// Xpath with the multiple attribute
		driver.findElement(By.xpath("//input[@type='text'][@name='q']")).sendKeys("Mobile");
		driver.findElement(By.xpath("//button[@class='_2iLD__']/*")).click();
		WebDriverWait wait=new WebDriverWait(driver, Duration.ofSeconds(10));
		String Mobiles=wait.until(ExpectedConditions.visibilityOfElementLocated(
				By.xpath("//a[@class='R0cyWM'][normalize-space()='Mobiles']"))).getText();
		System.out.println("Display text is: "+Mobiles);

		
		// Xpath with 'and' operator
		boolean display_img=driver.findElement(
				By.xpath("//img[@alt='MOTOROLA G96 5G (Pantone Ashleigh Blue, 128 GB)' and @class='DByuf4']")
				).isDisplayed();
		if (display_img) {
			System.out.println("Mobile phone displayed");
		}
		driver.findElement(
				By.xpath("//div[normalize-space()='MOTOROLA G96 5G (Pantone Ashleigh Blue, 128 GB)']")
				).click();
		wait.until(ExpectedConditions.visibilityOfElementLocated(
				By.xpath("//button[contains(text(),'Add to cart')]"))).click();
		// Xpath with 'or' operator
		//driver.findElement(By.xpath("//input[@placeholder='xyz' or @name='q']")).sendKeys("Phone");
		
		// Xpath with text() inner text
		//driver.findElement(By.xpath("//*[text()='Mobiles & Tablets']")).click();
		
		// Xpath with inner text
		/*boolean displaystatus=driver.findElement(By.xpath("//div[text()='Best of Electronics']")).isDisplayed();
		System.out.println(displaystatus);
		String value=driver.findElement(By.xpath("//div[text()='Best of Electronics']")).getText();
		System.out.println(value);*/
		
		// Xpath with contains ()
		//driver.findElement(By.xpath("//input[contains(@placeholder,'Search')]")).sendKeys("mobile");
		
		// Xpath with starts-with
		/*driver.findElement(By.xpath("//input[starts-with(@placeholder,'Search')]")).sendKeys("mobile");
		driver.findElement(By.xpath("//button[@type='submit' and contains(@class,'_2iLD__')]")).click();
		driver.findElement(By.xpath("//*[contains(@class, 'CGtC98')]")).click();*/
		
		// Chained xpath
		/*boolean imagestatus=driver.findElement(By.xpath("//div[@class='_16ZfEv']/a/picture/img")).isDisplayed();
		System.out.println(imagestatus);*/
		driver.quit();
	}

}
