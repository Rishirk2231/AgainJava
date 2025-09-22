package Automation;

import java.util.List;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;
import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.time.Duration;

//import io.github.bonigarcia.wdm.WebDriverManager;

public class DemoScripts {

	WebDriver driver;

	@Test(priority = 1)
	public void start() {

		//WebDriverManager.chromedriver().setup();

		driver = new ChromeDriver();

		driver.get("https://staging-ddpoints.mydd.app/supplier_v5/index.php");

		driver.manage().window().maximize();

	}

	@Test(priority = 2)
	public void script() throws InterruptedException, IOException {

		WebElement email = driver.findElement(By.id("username"));   // By means abstract class
		email.sendKeys("dhivyan@mydd.app");

		driver.findElement(By.id("password")).sendKeys("DDUser123");

		driver.findElement(By.name("submit")).click();

		Thread.sleep(5000);

		driver.findElement(By.linkText("Orders")).click();

		WebElement search = driver.findElement(By.id("sr_li"));
		search.sendKeys("Dashboard");
		search.sendKeys(Keys.ENTER);

		//		 boolean enabled = search.isDisplayed();
		//		 System.out.println(enabled);


		// It will give how many a tags in that page
		List<WebElement> links = driver.findElements(By.tagName("a"));
		System.out.println(links.size());   // 400

		//Using xpaths

		// When using text @ no needed in normal flow for example
		// //a[@id = "idname"]
		// //input[@name = "name"]
		// //submit[text() = "textword"]

		// When using contains keyword for that same like using text @ no needed for example
		//input[contains(@name,'forgot')]
		//a[contains(@id,'forgot')]
		//input[contains(text(),'forgot')]


		// When using table tr[1]/tr[2] 2ndrow and 2nd data
		WebElement table = driver.findElement(By.xpath("//table[@class=' table table-striped table-hover dataTable']//tr/td[2]"));

		String text = table.getText();
		System.out.println(text);

		table.click();

		WebElement currency = driver.findElement(By.xpath("//form[@name='currency_form']//child::label[text()='Currency']"));

		boolean displayed = currency.isDisplayed();
		System.out.println(displayed);

		WebElement msg = driver.findElement(By.id("dwo_message"));

		boolean enabled = msg.isEnabled();
		System.out.println(enabled);    // check able to enter the text in that field

		driver.navigate().back();

		//		WebElement check = driver.findElement(By.xpath("//input[@type='checkbox' and @id='checkAll']"));
		//		check.click();
		//		boolean selected = check.isSelected();
		//		System.out.println(selected);  // false its not selected

		String title = driver.getTitle();
		System.out.println(title);

		String currentUrl = driver.getCurrentUrl();
		System.out.println(currentUrl);


		// Getting this page code in an creating folder automatically and saves the code with pagesource.txt automatically
		//		String pageSource = driver.getPageSource();
		//		System.out.println(pageSource);
		//
		//		File folder = new File("PageSourceFolder");
		//		if (!folder.exists()) {
		//			folder.mkdir();
		//		}
		//
		//		// Create text file and write the page source
		//		FileWriter writer = new FileWriter("PageSourceFolder/pageSource.txt");
		//		writer.write(pageSource);
		//		writer.close();
		//
		//		System.out.println("Page source saved successfully.");


		driver.navigate().to("https://staging-ddpoints.mydd.app/supplier_v5/index.php?page=order_details&order_id=232928");
		driver.navigate().refresh();
		driver.navigate().back();
		driver.navigate().forward();

		WebElement msg1 = driver.findElement(By.id("dwo_message"));
		msg1.sendKeys("Rishikumar");

		String value = msg1.getAttribute("value");
		System.out.println(value);

		String classname = msg1.getAttribute("class");
		System.out.println(classname);

		String name = msg1.getAttribute("name");
		System.out.println(name);

		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));

		//		WebElement msgon = driver.findElement(By.linkText("Message on invoice"));
		//		String txt = msgon.getAttribute("innerHtml");
		//		System.out.println(txt);

		driver.navigate().back();

		// Checkbox clicking at a time 20 this xpath is getting input current node and with using parent //..

		List<WebElement> checkboxes = driver.findElements(By.xpath("//input[@name='invoice_id[]']//.."));

		//Checking all checkboxes
		//		for(WebElement checkbox: checkboxes) {
		//			if (!checkbox.isSelected()) { 
		//		        checkbox.click();
		//		    }
		//		}	

		// Only to check for first 2 checkboxes
		for(int i=0; i<2 && i<checkboxes.size(); i++) {
			WebElement checkbox = checkboxes.get(i).findElement(By.xpath(".//input[@name='invoice_id[]']/.."));
			if (!checkbox.isSelected()) { 
				checkbox.click();
			}	
		}

		WebElement apply = driver.findElement(By.xpath("//button[text() = 'Apply' and @onclick=' check_form();']"));
		apply.click();

		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));

		Alert alt = driver.switchTo().alert();
		alt.accept();

		try {
			// Orders page action dropdown and select proforma invoice
			WebElement action = driver.findElement(By.xpath("//p[@class='btn dropdown-toggle'][1]"));
			action.click();

			WebElement proformaOption = driver.findElement(By.xpath("(//a[contains(text(), 'Create Proforma invoice')])[1]"));
			proformaOption.click();

			Alert alt1 = driver.switchTo().alert();
			String text1 = alt1.getText();
			System.out.println(text1);  // Take and come the alert text what is in the alert
			alt1.dismiss();
		}
		catch(Exception e) {

			System.err.println("Action not worked");

		}
		finally {
			System.out.println("Finally all worked");

		}

		//Dropdowns
		// This is for selecting one from the dropdown

		WebElement dropdown = driver.findElement(By.id("dwo_delivery_boy"));

		Select s = new Select(dropdown);
		s.selectByIndex(3);

		dropdown = driver.findElement(By.id("dwo_delivery_boy"));

		s = new Select(dropdown);

		List<WebElement> options = s.getOptions();  //After given s.getoptions click ctrl + 1 and then give enhanced for loop
		for(WebElement opt:options) {

			System.out.println(opt.getText());
		}
		
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		
		//This is for selecting multiple ones from dropdowns
		
		driver.findElement(By.cssSelector(".dropdown-toggle")).click();

		
		List<WebElement> multidrop = driver.findElements(By.xpath("//input[@name='dwo_order_status[]']"));

		// Loop through each checkbox
		for (WebElement checkbox : multidrop) {
		    
		    WebElement label = checkbox.findElement(By.xpath("./parent::label"));
		    String labelText = label.getText().trim();

		    if (labelText.equals("Processing") || labelText.equals("Cancelled") || labelText.equals("Returned")) {
		        if (!checkbox.isSelected()) {
		            checkbox.click();
		        }
		        System.out.println("Selected: " + labelText);
		    }
		}
		
		//Explicit wait using for visibility of text, we can use either clickable and selected like that
		
		WebElement Bulk	 = driver.findElement(By.xpath("//button[text() ='Bulk Invoice Print']"));
		
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
		WebElement until = wait.until(ExpectedConditions.visibilityOf(Bulk));
		System.out.println(Bulk.getText());
		
		Boolean until2 = wait.until(ExpectedConditions.titleIs("DD Plus"));
		System.out.println(until2);
		
		// Unexpected alert if occurs
		
		WebElement apply1 = driver.findElement(By.xpath("//button[text() = 'Apply' and @onclick=' check_form();']"));
		apply1.click();
		
		WebDriverWait until1 = new WebDriverWait(driver, Duration.ofSeconds(10));
		
		Alert alt1 = wait.until(ExpectedConditions.alertIsPresent());
		alt1.accept();
		
	}

	@Test(priority = 3)
	public void quit() {

		//driver.close();
	}

	public static void main(String[] args) {

	}
}
