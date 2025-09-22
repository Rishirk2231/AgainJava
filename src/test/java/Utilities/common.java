package Utilities;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;

import Baseclass.baseclassdemo;

public class common extends baseclassdemo{
	
	
	public void doclick(By loc) {
		
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
		wait.until(ExpectedConditions.elementToBeClickable(loc)).click();
		
	}
	
	public String currentUrl() {
		
		String currentUrl = driver.getCurrentUrl();
		return currentUrl;
		
	}
	
	public static void navigateBack(WebDriver driver) {
        driver.navigate().back();
    }
	
	public static void selectByVisibleText(WebDriver driver, By loc, String text) {
		WebElement element = driver.findElement(loc);
	    Select select = new Select(element);
	    select.selectByVisibleText(text);
    }
	
	public static void selectByValue(WebDriver driver, By loc, String text) {
		WebElement element = driver.findElement(loc);
	    Select select = new Select(element);
	    select.selectByVisibleText(text);
    }
	
    public void doclickbutton(By loc) {
		
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
		wait.until(ExpectedConditions.elementToBeClickable(loc)).click();
		
	}
	

}
