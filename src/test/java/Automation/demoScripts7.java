package Automation;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;

public class demoScripts7 {
	
	WebDriver driver;
	
	//Data driven
	
	@Parameters({"url1"})
	@BeforeMethod
	public void url(String url1) {
		
		driver = new ChromeDriver();
		driver.get(url1);
		driver.manage().window().maximize();

	}
	
	@Parameters({"user","pass"})
	@Test
	public void login(String user, String pass) {
		
		driver.findElement(By.id("username")).sendKeys(user);
		driver.findElement(By.id("password")).sendKeys(pass);
		driver.findElement(By.name("submit")).click();
		
	}
	
	@AfterMethod
	public void quit() {
		
		//driver.quit();
		
	}

}
