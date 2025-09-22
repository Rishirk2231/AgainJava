package Baseclass;

import java.io.File;
import java.io.FileReader;
import java.io.IOException;
import java.util.Properties;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.annotations.AfterClass;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

import com.pages.demopage;

import Utilities.common;
import io.github.bonigarcia.wdm.WebDriverManager;

public class baseclassdemo {

	public static WebDriver driver;
	Properties prop;
	
	public static common com = new common();
	
	public static demopage dm = new demopage();


	@BeforeClass
	public void setup() throws IOException {

		if(driver==null) {
		File f = new File(System.getProperty("user.dir") + "\\src\\test\\resources\\Configfiles\\config.properties");

		FileReader fr = new FileReader(f);

		prop = new Properties();

		prop.load(fr);
		}

		if(prop.getProperty("browser").equalsIgnoreCase("chrome")){

			WebDriverManager.chromedriver().setup();
			driver = new ChromeDriver();
			driver.get(prop.getProperty("testurl"));
			driver.manage().window().maximize();

		}
		else if(prop.getProperty("browser").equalsIgnoreCase("Edge")){

			System.setProperty("webdriver.edge.driver", System.getProperty("user.dir") + "\\driver\\msedgedriver.exe");
			driver = new EdgeDriver();
			driver.get(prop.getProperty("testurl"));
			driver.manage().window().maximize();

		}
		else if(prop.getProperty("browser").equalsIgnoreCase("firefox")){

			WebDriverManager.firefoxdriver().setup();
			driver = new FirefoxDriver();
			driver.get(prop.getProperty("testurl"));
			driver.manage().window().maximize();

		}
		else {
			
			System.out.println("Open valid browser");
			
		}


	}
	
	
	@AfterClass
	public void tear() {
		
		//driver.quit();
	}




}
