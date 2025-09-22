package com.pages;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import BaseClass.baseClass;

public class Login_Page extends baseClass{

	By email = By.id("username");
	By pwd = By.id("password");
	By submit = By.name("submit");
	By text = By.linkText("Orders");


	public void login() {

		//Now we used for this from utilities

		com.entervalue(email, "dhivyan@mydd.app");
		com.entervalue(pwd, "DDUser123");
		com.doclick(submit);

		//		driver.findElement(email).sendKeys("dhivyan@mydd.app");
		//		driver.findElement(pwd).sendKeys("DDUser123");
		//		driver.findElement(submit).click();

	}

	public String fetchingtitle() {

     String fetchtitle = com.fetchtitle();
     return fetchtitle;
     

	}

	public String fetchingurl() {

     String fetchcurrenturl = com.fetchcurrenturl();
     return fetchcurrenturl;

	}


	public boolean checktext() {

		try {
			WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
			WebElement until = wait.until(ExpectedConditions.visibilityOfElementLocated(text));
			return until.isDisplayed();

		} catch (Exception e) {
			return false;
		}

	}




}
