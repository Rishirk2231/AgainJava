package com.pages;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.testng.Assert;

import Baseclass.baseclassdemo;
import Utilities.common;

public class demopage extends baseclassdemo{

	By link = By.linkText("destination of the week! The Beach!");
	By firstdropdown = By.name("fromPort");
	By lastdropdown = By.name("toPort");
	By findbutton = By.xpath("//input[@type='submit']");
	By table = By.xpath("//table[@class='table']//td[6]");


	public void linkclick() {

		com.doclick(link);
		common.navigateBack(driver);

	}
	
	public boolean urls() {
		
		String currentUrl = com.currentUrl();
		Assert.assertEquals(currentUrl, "https://blazedemo.com/vacation.html");
		return false;
		
	}

	public void firstdropdown() {

		common.selectByVisibleText(driver, firstdropdown, "Mexico City");

	}

	public void lastdropdown() {
		common.selectByValue(driver, lastdropdown, "London");
	}
	
	public void buttons() {	
		com.doclickbutton(findbutton);	
	}
	
	public void tables() {
		
		List<WebElement> text = driver.findElements(table);
		double sum = 0;
		
		for(WebElement price : text) {
			
			String text2 = price.getText().trim();   // "$472.56"
	        text2 = text2.substring(1);               // removes "$"
	        double value = Double.parseDouble(text2);
	        sum += value;
	        System.out.println("Price: " + value);

		}
		
		System.out.println("Total Sum of Prices = " + sum);
	}



}
