package day24;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class TwelthAutomationTest {

	public static void main(String[] args) {
		WebDriver driver=new ChromeDriver();
		driver.get("http://automationexercise.com");
		driver.manage().window().maximize();
		WebDriverWait wait=new WebDriverWait(driver, Duration.ofSeconds(10));
		wait.until(ExpectedConditions.titleIs("Automation Exercise"));
		String ExpectedTitle="Automation Exercise";
		String AcutalTitle=driver.getTitle();
		if(ExpectedTitle.equals(AcutalTitle)) {
			System.out.println("Title is verified");
		} else {
			System.out.println("Not verified");
		}
		// Locate the first product container
		WebElement firstProduct = driver.findElement(
		    By.xpath("(//div[@class='single-products'])[1]")
		);

		// Hover over the first product to reveal overlay
		Actions actions = new Actions(driver);
		actions.moveToElement(firstProduct).perform();

		// Click the "Add to cart" button inside the overlay
		WebElement addToCartBtn = driver.findElement(
		    By.xpath("(//div[@class='single-products'][1]//div[@class='overlay-content']//a[contains(@class,'add-to-cart')])[1]")
		);
		addToCartBtn.click();
		// Second product

		wait.until(ExpectedConditions.visibilityOfElementLocated(
		    By.xpath("//div[@class='modal-content']")   // wait for popup
		));
		driver.findElement(By.xpath("//button[normalize-space()='Continue Shopping']")).click();
		// Locate the first product container
		WebElement SecondProduct = driver.findElement(
		By.xpath("(//div[@class='single-products'])[2]")
		);

		// Hover over the first product to reveal overlay
		actions.moveToElement(SecondProduct).perform();

		// Click the "Add to cart" button inside the overlay
		WebElement addToCartBtn1 = driver.findElement(
			By.xpath("(//div[@class='single-products'])[2]//div[@class='overlay-content']//a[contains(@class,'add-to-cart')]")
		);
		addToCartBtn1.click();
		wait.until(ExpectedConditions.visibilityOfElementLocated(
			    By.xpath("//div[@class='modal-content']")   // wait for popup
			));
		driver.findElement(By.xpath("//u[normalize-space()='View Cart']")).click();


		wait.until(ExpectedConditions.visibilityOfElementLocated(
		    By.xpath("//a[normalize-space()='Blue Top']")
		));
		wait.until(ExpectedConditions.visibilityOfElementLocated(
		    By.xpath("//a[normalize-space()='Men Tshirt']")
		));

		String blueTop = driver.findElement(By.xpath("//a[normalize-space()='Blue Top']")).getText();
		String menTshirt = driver.findElement(By.xpath("//a[normalize-space()='Men Tshirt']")).getText();

		if (!blueTop.isEmpty() && !menTshirt.isEmpty()) {
		    System.out.println(blueTop+", "+menTshirt+" are present in the cart.");
		} else {
		    System.out.println("Verification failed.");
		}
		List<WebElement> row = driver.findElements(By.xpath("//table/tbody/tr"));
		for (int i=1; i<=row.size(); i++) {
			String price=driver.findElement(
					By.xpath("//table/tbody/tr[" + i + "]/td[3]")).getText();
			String quantity=driver.findElement(
					By.xpath("//table/tbody/tr[" + i + "]/td[4]")).getText();
			String total=driver.findElement(
					By.xpath("//table/tbody/tr[" + i + "]/td[5]")).getText();
			System.out.println(price +" | "+quantity+" | Total price is: "+total);
		}
		driver.quit();

	}

}
