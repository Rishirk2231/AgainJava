package Automation;

import java.io.File;
import java.io.FileReader;
import java.io.IOException;
import java.util.Properties;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

public class demoscripts8dataprovider {

    WebDriver driver;

    @BeforeClass
    public void setUp() {
        driver = new ChromeDriver();
        driver.manage().window().maximize();
    }

    // Method to open URL
    public void openURL(String url) {
        driver.get(url);
    }

    @DataProvider(name = "loginData")
    public Object[][] loginData() {
        return new Object[][] {
            {"rishi@gmail.com", "37823748234"},
            {"rishi123@gmail.com", "jdfjkdbsjfdf"},
            {"dhivyan@mydd.app", "DDUser123"}
        };
    }

    @Test
    public void launchApp() {
        openURL("https://staging-ddpoints.mydd.app/supplier_v5/index.php?page=index");
    }

    @Test(dataProvider = "loginData", dependsOnMethods = "launchApp")
    public void loginTest(String uname, String pwd) {
        driver.findElement(By.id("username")).clear();
        driver.findElement(By.id("username")).sendKeys(uname);
        driver.findElement(By.id("password")).clear();
        driver.findElement(By.id("password")).sendKeys(pwd);
        //driver.findElement(By.name("submit")).click();
    }
    
    // Getting datas from config file
    
    @Test
    public void dataexcel() throws IOException {
    	
    	File f = new File(System.getProperty("user.dir")+"\\src\\test\\resources\\Configfiles\\config.properties");
    	
    	FileReader fr = new FileReader(f);
    	
    	Properties prop = new Properties();
    	
    	prop.load(fr);
    	
    	System.out.println(prop.getProperty("browser"));
    	System.out.println(prop.getProperty("testUrl"));
    		
    }
    

    @AfterClass
    public void tearDown() {
        //driver.quit();
    }
}