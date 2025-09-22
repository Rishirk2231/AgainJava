package Automation;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.Status;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;

import io.github.bonigarcia.wdm.WebDriverManager;

public class ExtentReportdemo {

	WebDriver driver;
	ExtentReports extent;
	ExtentSparkReporter spark;
	ExtentTest test;


	@BeforeTest
	public void demo() {

		extent = new ExtentReports();
		spark = new ExtentSparkReporter(System.getProperty("user.dir") + "\\Reports\\extentreport.html");
		extent.attachReporter(spark);

	}

	@Test
	public void sigin() {	

		//		WebDriverManager.chromedriver().setup();
		//		WebDriver driver = new ChromeDriver();	

		test = extent.createTest("Sign in succesfully got");
		test.log(Status.PASS, "User succesfully signed in");

	}

	@Test
	public void homepage() {

		test = extent.createTest("Home page entered succesfully").assignAuthor("Rishi").assignCategory("Home").assignDevice("Chrome");
		test.pass("Home page entered succesfully without delays");	

	}

	@Test
	public void productpage() {

		test = extent.createTest("Product page entered succesfully").assignAuthor("Rishi").assignCategory("Product").assignDevice("edge");
		test.fail("Product page not comes");	

	}
	
	@AfterTest
	public void quit() {
		
		extent.flush();
	}
	
	

}
