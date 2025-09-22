package Automation;

import java.awt.AWTException;
import java.awt.Dimension;
import java.awt.Rectangle;
import java.awt.Robot;
import java.awt.Toolkit;
import java.awt.image.BufferedImage;
import java.io.File;
import java.io.IOException;
import java.time.Duration;

import javax.imageio.ImageIO;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.By;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.ITestResult;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;
import org.openqa.selenium.support.ui.Select;

public class DemoScript2 {
	
	WebDriver driver;

	@BeforeMethod
	public void start() {

		//WebDriverManager.chromedriver().setup();

		driver = new ChromeDriver();

		driver.get("https://demo.automationtesting.in/Frames.html");

		driver.manage().window().maximize();

	}
	
	@Test
	public void script() throws IOException, AWTException {
		
		// Started Frames here
		
		//Single frame done
		
		driver.switchTo().frame("singleframe");

		WebElement text = driver.findElement(By.xpath("//input[@type='text']"));
		text.sendKeys("Selenium");
		System.out.println("Selenium text inserted");

		text.clear();
		text.sendKeys("Frames");
		System.out.println("Frames text inserted");

		driver.switchTo().defaultContent();

		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));

		// Click on Iframe with in an Iframe
		WebElement nextframe = driver.findElement(By.xpath("//a[text()='Iframe with in an Iframe']"));
		nextframe.click();
		System.out.println("Clicked on Iframe with in an Iframe tab");
		
		WebElement outerframe = driver.findElement(By.xpath("//iframe[@src='MultipleFrames.html']"));
		driver.switchTo().frame(outerframe);
		
		WebElement innerframe = driver.findElement(By.xpath("//iframe[@src='SingleFrame.html']"));
		driver.switchTo().frame(innerframe);
		
		WebElement text1 = driver.findElement(By.xpath("//input[@type='text']"));
		text1.sendKeys("Selenium");
		System.out.println("Selenium text inserted in iframe nested");
		
		//Switched to parent frame athavadhu 1st frame
		
		driver.switchTo().parentFrame();
		
		WebElement parentframe = driver.findElement(By.xpath("//h5[text()='Nested iFrames']"));
		System.out.println(parentframe.getText());
		
		TakesScreenshot(driver, "Screenshot");
		Screenshotcomplete();
		
		driver.navigate().to("https://chercher.tech/practice/frames.php");
		
		driver.switchTo().frame(0);
		
//		WebElement pageouterframe = driver.findElement(By.xpath("//b[@text='Inner Frame Check box :']"));
//		driver.switchTo().frame(pageouterframe);
		
		driver.switchTo().frame(0);
		
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
		
		WebElement checkbox = driver.findElement(By.xpath("//input[@id='a']"));
		checkbox.click();
		System.out.println("Checkbox clicked ");
		
		driver.switchTo().parentFrame();
		
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
		
		WebElement topic = driver.findElement(By.xpath("//input[@type='text']"));
		topic.sendKeys("Rishi");
		System.out.println("Topic written");
		
		driver.switchTo().defaultContent();
		
		driver.switchTo().frame(1);
		
		WebElement dropdown = driver.findElement(By.id("animals"));
		
		Select s = new Select(dropdown);
		s.selectByIndex(2);
		
		System.out.println("Big baby cat selected");
		
		TakesScreenshot(driver, "Screenshot");
		
		Screenshotcomplete();
		
	}
	
	@AfterMethod
	public void tearDown(ITestResult result) throws IOException {
	    if (result.getStatus() == ITestResult.FAILURE) {
	        TakesScreenshot(driver, result.getName());
	    }
	    driver.quit();
	}
	
	// Taking screenshot
	public void TakesScreenshot(WebDriver driver, String name) throws IOException {
		
		TakesScreenshot tks = (TakesScreenshot)driver;
		File temp = tks.getScreenshotAs(OutputType.FILE);
		
		File folder = new File("./screenshot");
	    if (!folder.exists()) {
	        folder.mkdir();
	    }

	    File dest = new File(folder, name + System.currentTimeMillis() + ".png");
	    FileUtils.copyFile(temp, dest);
	    System.out.println("Screenshot saved: " + dest.getAbsolutePath());	
		
	}
	
	
	//Robot framework for complete screenshot including url but before takesscreenshot it will only takes page SS without url
	public void Screenshotcomplete() throws AWTException, IOException {
		
		Robot r = new Robot();
		
		Dimension d = Toolkit.getDefaultToolkit().getScreenSize();
		
		Rectangle rect = new Rectangle(d);
		BufferedImage b = r.createScreenCapture(rect);
		
		File desc = new File("./screenshot/Robot" + System.currentTimeMillis()+ ".png");
		
		ImageIO.write(b, "png", desc);
		
		String property = System.getProperty("user.dir");
		System.out.println(property);
		
	}

}
