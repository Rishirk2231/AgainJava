package Automation;

import java.io.File;
import java.io.IOException;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.By;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;

import io.github.bonigarcia.wdm.WebDriverManager;

public class ExtentReportScreenshot {
	
	WebDriver driver;
	ExtentReports extent;
	ExtentSparkReporter spark;
	ExtentTest test;
	
	
	@BeforeTest
	public void launch() {
		
		WebDriverManager.chromedriver().setup();
		driver = new ChromeDriver();
		driver.get("https://www.google.com");
		driver.manage().window().maximize();
		extent = new ExtentReports();
		spark = new ExtentSparkReporter(System.getProperty("user.dir") + "\\Reports\\extentreport.html");
		extent.attachReporter(spark);
		
	}
	
	@Test
	public void check() {
		
		test = extent.createTest("Check the title").assignAuthor("Rishi").assignCategory("Title text").assignDevice("chrome");
		String title = driver.getTitle();
		
		if(title.equals("Google")) {
		test.pass("Title match");
		}
		else {
			test.fail("Title not matched");
		}
		
		System.out.println(title);
	}
	
	@Test
	public void getlink() throws IOException {
		
		
		test = extent.createTest("Opening the about page").assignAuthor("Rishi").assignCategory("About page").assignDevice("edge");
		
		
		try {
		driver.findElement(By.linkText("about")).click();
		}
		catch(Exception e) {
			
			test.fail("Link doesn't open" + e.getMessage());  // --> Give the message in report 
			test.addScreenCaptureFromPath(screenshot());
			System.out.println("Handled the exception");
			
		}
		
	}
	
	public String screenshot() throws IOException {
		
		TakesScreenshot tks = (TakesScreenshot) driver;
		File temp = tks.getScreenshotAs(OutputType.FILE);
		
		File dest = new File("./screenshotfail/newgoogle" + ".png");
		
		FileUtils.copyFile(temp, dest);
		
		String absolutePath = dest.getAbsolutePath();
		return absolutePath;
		
		
		
	}
	
	
	@AfterTest
	public void tear() {
		
		extent.flush();
		//driver.quit();
	}

}
