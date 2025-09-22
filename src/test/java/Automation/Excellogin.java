package Automation;

import org.openqa.selenium.By;
import org.testng.annotations.Test;

import BaseClass.baseClass;

public class Excellogin extends baseClass{
	
	@Test(dataProviderClass = ExcelReader.class, dataProvider = "getData")
	public void login(String firstName, String lastName, String address, String email, String phone) {
		
		driver.findElement(By.xpath("//input[@placeholder='First Name']")).sendKeys(firstName);
        driver.findElement(By.xpath("//input[@placeholder='Last Name']")).sendKeys(lastName);
        driver.findElement(By.xpath("//textarea[@ng-model='Adress']")).sendKeys(address);
        driver.findElement(By.xpath("//input[@type='email']")).sendKeys(email);
        driver.findElement(By.xpath("//input[@type='tel']")).sendKeys(phone);
		
	}
}
