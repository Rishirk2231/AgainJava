package Automation;

import java.awt.AWTException;
import java.awt.Robot;
import java.awt.event.KeyEvent;
import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class DemoScript5 {

	WebDriver driver;

	@BeforeMethod
	public void start() {

		//WebDriverManager.chromedriver().setup();

		driver = new ChromeDriver();

		driver.get("https://www.google.co.in/");

		driver.manage().window().maximize();

		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));

	}

	@Test
	public void script() throws AWTException {

		WebElement gmail = driver.findElement(By.linkText("Gmail"));

		Actions act = new Actions(driver);
		act.moveToElement(gmail).contextClick().build().perform();

		// Moving to gmail and in dropdown go to 3rd one and enter using robot class

		Robot r = new Robot();

		r.keyPress(KeyEvent.VK_DOWN);
		r.keyRelease(KeyEvent.VK_DOWN);

		r.keyPress(KeyEvent.VK_DOWN);
		r.keyRelease(KeyEvent.VK_DOWN);

		r.keyPress(KeyEvent.VK_DOWN);
		r.keyRelease(KeyEvent.VK_DOWN);

		r.keyPress(KeyEvent.VK_ENTER);
		r.keyRelease(KeyEvent.VK_ENTER);

		// We can do this by up format or else we can do by down format using for loop for down

		//		for(int i=0; i<=3; i++) {
		//		r.keyPress(KeyEvent.VK_DOWN);
		//		r.keyRelease(KeyEvent.VK_DOWN);
		//		}
		//		
		////		r.keyPress(KeyEvent.VK_DOWN);
		////		r.keyRelease(KeyEvent.VK_DOWN);
		////		
		////		r.keyPress(KeyEvent.VK_DOWN);
		////		r.keyRelease(KeyEvent.VK_DOWN);
		//		
		//		r.keyPress(KeyEvent.VK_ENTER);
		//		r.keyRelease(KeyEvent.VK_ENTER);


		//Javascript Executor

		driver.navigate().to("https://demo.nopcommerce.com/register");

		WebElement male = driver.findElement(By.id("gender-male"));

		WebElement name = driver.findElement(By.id("FirstName"));

		JavascriptExecutor jse = (JavascriptExecutor) driver;

		jse.executeScript("arguments[0].click();arguments[1].value='Rishi'", male,name);

		// For scrolling function
		jse.executeScript("window.scrollBy(0,1000);");

		//Scrolling until particular element

		WebElement text = driver.findElement(By.linkText("nopCommerce"));

		jse.executeScript("arguments[0].click();", text);

		//		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
		//		WebElement text1 = wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//*[contains(text(),'Copyright © 2008-2025 nopCommerce. All rights reserved.')]")));
		//		
		//		jse.executeScript("arguments[0].scrollIntoView(true);", text1);

		//Draw border with javascript

		driver.navigate().to("https://www.facebook.com/");

		WebElement name1 = driver.findElement(By.id("email"));

		jse.executeScript("arguments[0].style.border='3px solid red';", name1);

		//To know the color of the field

		WebElement login = driver.findElement(By.name("email"));

		String loginbgcolor = login.getCssValue("background-color");  // rgba(255, 255, 255, 1)

		System.out.println(loginbgcolor);

		String logincolor = login.getCssValue("color");  // rgba(29, 33, 41, 1)

		System.out.println(logincolor);

		// To know  where the operation was it was blink or flash the color in button

		String bgcolor = "rgb(245, 66, 81)";

		for(int i=0; i<100; i++) {

			jse.executeScript("arguments[0].style.backgroungColor= '"+ loginbgcolor + "' ;", login);

			jse.executeScript("arguments[0].style.backgroungColor= '"+ bgcolor + "' ;", login);
		}

		jse.executeScript("arguments[0].click();", login);

		// For refresh

		jse.executeScript("history.go(0);"); // (or) location.reload

		// To get the Current URL using js we do this

		String url = jse.executeScript("return document.URL;").toString();

		System.out.println(url);
		
		//To get the title using js

		String title = jse.executeScript("return document.title;").toString();

		System.out.println(title);



	}


	@AfterMethod
	public void end() {

		//driver.quit();
	}	

}
