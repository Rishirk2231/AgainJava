package Automation;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

public class DemoScript6 {
	
	WebDriver driver;

	@BeforeMethod
	public void start() {

		//WebDriverManager.chromedriver().setup();

		driver = new ChromeDriver();

		driver.get("https://jqueryui.com/datepicker/");

		driver.manage().window().maximize();

		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));

	}
	
	@Test
	public void demo() {
		
		driver.switchTo().frame(0);
			
		//For sending date in text
		
		WebElement input = driver.findElement(By.id("datepicker"));
		//input.sendKeys("07/08/2025");
		input.click();
		
		// Sending date which we select
		
		String month = "August";
		String year = "2025";
		String date = "25";
		
		while(true)
		{
			String mon = driver.findElement(By.xpath("//*[@id=\"ui-datepicker-div\"]/div/div/span[1]")).getText();
			String yr = driver.findElement(By.xpath("//*[@id=\"ui-datepicker-div\"]/div/div/span[2]")).getText();
			
			if(mon.equals(month) && (year.equals(yr))) {
				break;
			}
			else {
				
				driver.findElement(By.xpath("//span[text()='Next']")).click();	
			}
		}
		
		//To pick the date
		
		List<WebElement> dates = driver.findElements(By.xpath("//table[@class='ui-datepicker-calendar']//tr/td/a"));
		
		for(WebElement alldate : dates) {
			
			String d = alldate.getText();
			
			if(d.equals(date)) {
				
				alldate.click();
				break;
			}
		}
		
	}
	
	@Test
	public void secondtest() {
		
		// Upload the file
		
		driver.navigate().to("https://testpages.herokuapp.com/styled/file-upload-test.html");
		
		WebElement upload = driver.findElement(By.id("fileinput"));
		upload.sendKeys("D:\\SampleResumes_Tips_Startups");
		
	}
	
	
	
	@AfterMethod
	public void end() {

		//driver.quit();
	}	

}
