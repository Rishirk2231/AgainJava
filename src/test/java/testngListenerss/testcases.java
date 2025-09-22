package testngListenerss;

import java.io.File;
import java.io.IOException;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.Test;

import io.github.bonigarcia.wdm.WebDriverManager;

public class testcases {
	
	
	@Test
	public void testcase1() {

		Assert.assertTrue(true);   // this is will pass
		
	}
	
	@Test
	public void testcase2() {

		Assert.assertEquals(true, false);  // this will fail
		
		
	}
	
	@Test(dependsOnMethods = "testcase2")
	public void testcase3() {

		Assert.assertTrue(true);    // if this is pass based on it will run testcase2
		
	}
	
	
	

}
