package Automation;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.Assert;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;

import io.github.bonigarcia.wdm.WebDriverManager;

public class crossbrowser {
	
	WebDriver driver;
	
	
	@BeforeTest
	@Parameters({"browsernames"})
	public void crosstest(String browsername) {

	    switch (browsername) {

	        case "chrome":
	            WebDriverManager.chromedriver().setup();
	            driver = new ChromeDriver();
	            break;

	        case "edge":
	        	System.setProperty("webdriver.edge.driver", System.getProperty("user.dir") + "\\driver\\msedgedriver.exe");
	            driver = new EdgeDriver();
	            break;

	        case "firefox":
	            WebDriverManager.firefoxdriver().setup();
	            driver = new FirefoxDriver();
	            break;

	        default:
	            throw new IllegalArgumentException("Browser not supported: " + browsername);
	    }

	    driver.get("https://www.google.com/");  
	    //driver.manage().window().maximize();  // or else we will give here commonly
	}
	
	@BeforeMethod
	public void maximize() {    // The all browsers will open in minimize only but if we give this before method it will maximize the browser
		
		driver.manage().window().maximize();
		
	}
		
		
	    @Test
		public void title() {
			
			String actualtitle = driver.getTitle();
			Assert.assertEquals(actualtitle, "Google");
		}
		
		
		@AfterTest
		public void teardown() {
			
			//driver.quit();
			
		}
	}


