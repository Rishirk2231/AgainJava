package Automation;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.Keys;
import org.openqa.selenium.Point;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.interactions.Action;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

public class DemoScript4 {

	WebDriver driver;

	@BeforeMethod
	public void start() {

		//WebDriverManager.chromedriver().setup();

		driver = new ChromeDriver();

		driver.get("https://testautomationpractice.blogspot.com/");

		driver.manage().window().maximize();

		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));

	}

	@Test
	public void script() {

		//Handling web tables static

		// This is for rows
		List<WebElement> allrows = driver.findElements(By.xpath("//table[@name='BookTable']//tr"));

		int rows = allrows.size();
		System.out.println(rows);

		//This is for columns

		List<WebElement> allcolumns = driver.findElements(By.xpath("//table[@name='BookTable']//th"));

		int columns = allcolumns.size();
		System.out.println(columns);


		//Read all the data present in web table

		for(int row=2; row<=rows; row++) {

			for(int col=1; col<=columns; col++) {

				String text = driver.findElement(By.xpath("//table[@name='BookTable']//tr[" + row + "]/td[" + col + "]")).getText();
				System.out.print(text + " ");
			}
			System.out.println();
		}

		//Read the datas based on specific condition, when author is amit fetch the book name

		for(int row = 2; row<=rows; row++) {

			String author = driver.findElement(By.xpath("//table[@name='BookTable']//tr[" + row + "]//td[2]")).getText();

			if(author.equals("Amod")) {

				String bookname = driver.findElement(By.xpath("//table[@name='BookTable']//tr[" + row + "]//td[1]")).getText();
				System.out.println("When author is amod and the book name is:" + bookname);			
			}
		}

		//Read the datas based on specific condition, when author is Mukesh fetch the book name and sub and mark

		for(int row = 2; row<=rows; row++) {

			String author1 = driver.findElement(By.xpath("//table[@name='BookTable']//tr[" + row + "]//td[2]")).getText();

			if(author1.equals("Mukesh")) {

				String bookname = driver.findElement(By.xpath("//table[@name='BookTable']//tr[" + row + "]//td[1]")).getText();
				System.out.println("When author is mukesh and the book name is:" + bookname);		

				String subject = driver.findElement(By.xpath("//table[@name='BookTable']//tr[" + row + "]//td[3]")).getText();
				System.out.println(subject);

				String mark = driver.findElement(By.xpath("//table[@name='BookTable']//tr[" + row + "]//td[4]")).getText();
				System.out.println(mark);

			}
		}

		//Just take the price and add all price amount together
		List<WebElement> price = driver.findElements(By.xpath("//table[@name='BookTable']//td[4]"));

		int sum = 0;

		for(WebElement prices : price) {

			String pp = prices.getText();
			System.out.println(pp);

			// Convert the string to integer
			int pricee = Integer.parseInt(pp);

			sum = sum + pricee;
		}
		System.out.println("Total:"+sum);

	}

	@Test
	public void script2() {

		List<WebElement> alltags = driver.findElements(By.tagName("a"));

		for(WebElement tags : alltags) {

			String url = tags.getAttribute("href");
			ForBrokenLinks.brokenlinks(url);
		}
		
		//Google
		
		driver.get("https://www.google.com");
		WebElement search = driver.findElement(By.name("q"));
		search.sendKeys("Selenium WebDriver" + Keys.ENTER);

		driver.navigate().to("https://www.amazon.in/");

//		//Mouse Hover

		WebElement arrow = driver.findElement(By.xpath("(//button[@class='nav-flyout-button nav-icon nav-arrow'])[2]"));

		WebElement orders = driver.findElement(By.xpath("//span[text()='Your Orders']"));

		Actions act = new Actions(driver);

		act.moveToElement(arrow).perform();

		act.moveToElement(orders).click().perform();

		//Right click

		driver.navigate().to("https://www.google.com");

		WebElement gmail = driver.findElement(By.linkText("Gmail"));

		// act.contextClick(gmail).perform();

		act.moveToElement(gmail).contextClick(gmail).build().perform(); // why we are build using means to perform contextclick and movetoelement in same line that time we use build and perform if we use only one build is no need.

		//Double click

		driver.navigate().to("https://demo.guru99.com/test/simple_context_menu.html");

		WebElement doubleclick = driver.findElement(By.xpath("//button[text()='Double-Click Me To See Alert']"));

		act.doubleClick(doubleclick).perform();

		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(5));
		Alert alert = wait.until(ExpectedConditions.alertIsPresent());
		alert.accept();

		//Drag and drop

		driver.navigate().to("https://demoqa.com/droppable");

		WebElement drag = driver.findElement(By.id("draggable"));

		WebElement drop = driver.findElement(By.id("droppable"));

		act.dragAndDrop(drag, drop).perform();
		
		driver.findElement(By.id("droppableExample-tab-accept")).click();
		
		WebDriverWait wait1 = new WebDriverWait(driver, Duration.ofSeconds(10));
		WebElement drag1 = wait1.until(ExpectedConditions.elementToBeClickable(By.id("acceptable")));
		WebElement drag2 = wait1.until(ExpectedConditions.elementToBeClickable(By.id("notAcceptable")));
		WebElement drop1 = wait1.until(ExpectedConditions.elementToBeClickable(By.id("droppable")));

		// Optional: Scroll into view (if needed)
		((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", drop1);

		act.dragAndDrop(drag1, drop1).perform();
		act.dragAndDrop(drag2, drop1).perform();


		driver.navigate().to("https://testautomationpractice.blogspot.com/");
		
		System.out.println();

		WebElement minSlider = driver.findElement(By.xpath("(//div[@id='slider-range']//span)[1]"));

		WebElement maxSlider = driver.findElement(By.xpath("(//div[@id='slider-range']//span)[2]"));

		Point location = minSlider.getLocation();

		System.out.println(location);   // (1167, 2019)

		Point location2 = maxSlider.getLocation();

		System.out.println(location2);  // (1296, 2019)

		act.dragAndDropBy(minSlider, 1800, 2019).perform();
		
		act.dragAndDropBy(maxSlider, -400, 2019).perform();
		
		driver.navigate().to("https://staging-ddpoints.mydd.app/supplier_v5/index.php");
		
		WebElement email = driver.findElement(By.id("username"));
		
		//1. Send the text to email as rishi
		
		act.sendKeys(email, "rishi").perform();
		
		//2. Given ctrl + a
		
		act.keyDown(Keys.CONTROL).sendKeys("a").keyUp(Keys.CONTROL).build().perform();
		
		//3. Given ctrl + c
		
		act.keyDown(Keys.CONTROL).sendKeys("c").keyUp(Keys.CONTROL).build().perform();
		
		//4. Moving to password field with tab
		
		act.sendKeys(Keys.TAB).perform();
		
		//5. Pasting the text in password field
		
		act.keyDown(Keys.CONTROL).sendKeys("v").keyUp(Keys.CONTROL).build().perform();
		
		//6. Tab two times one is icon and another for signin button
		
		act.sendKeys(Keys.TAB).perform();
		
		//7. Given click in signin button
		
		act.sendKeys(Keys.ENTER).perform();

	}


	@AfterMethod
	public void end() {

		//driver.quit();
	}

}
