package testngListenerss;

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

import io.github.bonigarcia.wdm.WebDriverManager;

public class sstestcases {

	public static WebDriver driver;


	@BeforeTest
	public void launch() {

		WebDriverManager.chromedriver().setup();
		driver = new ChromeDriver();
		driver.get("https://staging-ddpoints.mydd.app/supplier_v5/create_order/index.php");

	}

	@Test
	public void test() {

		driver.findElement(By.id("mail")).sendKeys("maaa");

	}

	@AfterTest
	public void teardown() {

		//driver.quit();

	}

	public static void takescreenshot() {

		TakesScreenshot tks = (TakesScreenshot)driver;
		File temp = tks.getScreenshotAs(OutputType.FILE);

		File dest = new File("./screenshotfail/image" + System.currentTimeMillis() + ".png");

		dest.getParentFile().mkdirs();
		try {
			FileUtils.copyFile(temp, dest);
		} catch (IOException e) {
			e.printStackTrace();
		}


	}

}
