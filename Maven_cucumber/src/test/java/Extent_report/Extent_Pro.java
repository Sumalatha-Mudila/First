package Extent_report;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.Status;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;
import com.aventstack.extentreports.reporter.configuration.Theme;

public class Extent_Pro {
	static ExtentReports extent;
	static ExtentSparkReporter spark;
	
	@BeforeClass
	public void starttest() {
		extent = new ExtentReports();
		spark = new ExtentSparkReporter("target/Spark.html");
	}
	@Test
	public void extenttest() {
		spark.config().setTheme(Theme.DARK);
		spark.config().setDocumentTitle("AutomationReport");
		spark.config().setReportName("ReportDemo");
		
		extent.attachReporter(spark);
		
		ExtentTest test = extent.createTest("logintest").assignAuthor("Suma").assignCategory("smoke").assignDevice("Chrome");
		test.pass("login test Successful");
		test.info("url loaded");
		test.pass("login test compiled successful");
		
		ExtentTest test1 = extent.createTest("HomePage test.").assignAuthor("Suma1").assignCategory("regression");
		test1.pass("homePage Successfull");
		test1.info("value entered");
		test1.pass("homePage test fails");
		
		WebDriver driver=new ChromeDriver();
		driver.get("https://www.google.com");
		if(driver.getTitle().equals("Google1"))
		{
			test.log(Status.PASS,"Navigated to the specified URL");
		}
		else 
		{
			test.log(Status.FAIL,"Test Failed");
		}
		driver.quit();
		
	}
    @AfterMethod
   public void teardown() {
    	extent.flush();
    }

}
