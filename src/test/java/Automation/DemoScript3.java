package Automation;

import java.awt.AWTException;
import java.io.IOException;
import java.time.Duration;
import java.util.List;
import java.util.Set;
import java.util.ArrayList;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.testng.ITestResult;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

public class DemoScript3 {

	WebDriver driver;

	@BeforeMethod
	public void start() {
		
		ChromeOptions c = new ChromeOptions();
		//c.addArguments("--headless"); // It will no open the browsers it runs in console and brings o/p
		//c.setHeadless(true);
		c.addArguments("--incognito");  // In incognito it will open browser 

		//WebDriverManager.chromedriver().setup();

		driver = new ChromeDriver(c);

		driver.get("https://staging-ddpoints.mydd.app/supplier_v5/index.php");

		driver.manage().window().maximize();

		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));

	}

	@Test
	public void script() {

		WebElement email = driver.findElement(By.id("username"));   // By means abstract class
		email.sendKeys("dhivyan@mydd.app");

		driver.findElement(By.id("password")).sendKeys("DDUser123");

		driver.findElement(By.name("submit")).click();

		driver.findElement(By.linkText("Orders")).click();

		//driver.findElement(By.xpath("//table[@class=' table table-striped table-hover dataTable']/tbody/tr[1]/td[13]")).click();

		List<WebElement> action = driver.findElements(By.xpath("//table[@class=' table table-striped table-hover dataTable']/tbody/tr[1]/td"));

		for(WebElement act : action) {

			String text = act.getText();
			System.out.println(text);

			if(text.equals("Action")) {

				act.click();
			}
		}

		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));

		// Now list the action dropdowns

		List<WebElement> invoice = driver.findElements(By.xpath("//ul[@class='dropdown-menu show']/a"));

		for(WebElement act1 : invoice) {

			String text1 = act1.getText();
			System.out.println(text1);

			if(text1.equalsIgnoreCase("Invoice")) {
				act1.click();
			}

		}

		// Windows handling started
		String parentwindow = driver.getWindowHandle();   // Get the parent window id
		System.out.println(parentwindow);                  // BD7D5CD840AAFC14540893603329EFC3

		System.out.println();
		System.out.println("Now getting all windows unique id and title");

		Set<String> windowHandles = driver.getWindowHandles();

		for(String allid : windowHandles) {

			System.out.println(allid);   //Gets the parent and as well as child window unique id

			driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
			// How to switch to child window
			driver.switchTo().window(allid);
			String title = driver.getTitle();
			System.out.println(title);

		}

		for(String allid : windowHandles) {

			System.out.println(allid);   //Gets the parent and as well as child window unique id

			driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
			// How to switch to child window
			driver.switchTo().window(allid);
			String currenturl = driver.getCurrentUrl();
			System.out.println(currenturl);
			
//			// Only print if it equals that current url and close particularly that window
			if(currenturl.equals("https://staging-ddpoints.mydd.app/supplier_v5/index.php?page=orders")) {
			//driver.close();
			}

		}
		
		// List is for if we have 10 tabs particularly if we want to go to one tab we can use it has in list using getwindowhandles or varname for windowhandles
		
		//List<String> l = new ArrayList<>(driver.getWindowHandles());
		List<String> l = new ArrayList<>(windowHandles);
		driver.switchTo().window(l.get(1));
        String title = driver.getTitle();
        System.out.println(title);

		//		driver.navigate().to("https://www.orangehrm.com/");
		//		
		//		JavascriptExecutor js = (JavascriptExecutor) driver;
		//		js.executeScript("window.scrollTo(0, document.body.scrollHeight)");
		//		
		//		driver.findElement(By.xpath("((//a[contains(text() , 'CS & Support')])[3]")).click();


	}

	@AfterMethod
	public void tearDown(ITestResult result) throws IOException {
		if (result.getStatus() == ITestResult.FAILURE) {
			//TakesScreenshot(driver, result.getName());
		}
		//driver.quit();
	}


}
