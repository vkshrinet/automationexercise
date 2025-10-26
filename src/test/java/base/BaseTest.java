package base;

import java.io.File;
import java.io.IOException;

import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.io.FileHandler;
import org.testng.ITestResult;
import org.testng.annotations.AfterClass;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeClass;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;
import com.aventstack.extentreports.reporter.configuration.Theme;

import utils.DriverFactory;

public class BaseTest {

    protected WebDriver driver;
    protected static ExtentReports extent;
    protected static ExtentTest test;
    private static ExtentSparkReporter spark;

    @BeforeClass
    public void setup() {
        driver = DriverFactory.getDriver("chrome");
        driver.get("https://automationexercise.com/");

        // --- Extent Report Setup ---
        spark = new ExtentSparkReporter("./reports/AutomationReport.html");
        spark.config().setDocumentTitle("Automation Exercise Report");
        spark.config().setReportName("User Registration Test Report");
        spark.config().setTheme(Theme.STANDARD);

        extent = new ExtentReports();
        extent.attachReporter(spark);
        extent.setSystemInfo("Tester", "Vivek Singh");
        extent.setSystemInfo("Browser", "Chrome");
    }

    @AfterMethod
    public void captureStatus(ITestResult result) throws IOException {
        if (result.getStatus() == ITestResult.FAILURE) {
            test.fail(result.getThrowable());
            // Screenshot on failure
            File src = ((TakesScreenshot) driver).getScreenshotAs(OutputType.FILE);
            String path = "./reports/screenshots/" + result.getName() + ".png";
            File dest = new File(path);
            dest.getParentFile().mkdirs();
            FileHandler.copy(src, dest);
            test.addScreenCaptureFromPath(path);
        } else if (result.getStatus() == ITestResult.SUCCESS) {
            test.pass("Test passed successfully!");
        } else if (result.getStatus() == ITestResult.SKIP) {
            test.skip("Test skipped.");
        }
    }

    @AfterClass
    public void tearDown() {
        DriverFactory.quitDriver();
        extent.flush(); // Generate the HTML report
    }
}
