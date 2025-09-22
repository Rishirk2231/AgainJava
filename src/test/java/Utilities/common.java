package Utilities;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import BaseClass.baseClass;

public class common extends baseClass {
	
	public void entervalue(By loc, String text)
	{
		
		driver.findElement(loc).sendKeys(text);
		
	}
	
	public void doclick(By loc)
	{
		
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
		wait.until(ExpectedConditions.elementToBeClickable(loc)).click();
		
	}
	
	public String fetchtitle()

	{
		String title = driver.getTitle();
		return title;
	}
	
	public String fetchcurrenturl()

	{
		String currentUrl = driver.getCurrentUrl();
		return currentUrl;
	}
}
