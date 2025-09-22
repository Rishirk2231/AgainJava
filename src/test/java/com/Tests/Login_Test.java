package com.Tests;

import org.testng.Assert;
import org.testng.annotations.Test;

import BaseClass.baseClass;

public class Login_Test extends baseClass{
	
	
	@Test(priority = 1)
	public void textcheck() {
		
		boolean b = login.checktext();
		Assert.assertTrue(b);
		System.out.println(b);
		
	}
	
	@Test(priority = 0)
	public void logins() {
		
		login.login();
		
	}
	
	@Test(priority = 3)
	public void checktitle() {
		
		String actualtitle = login.fetchingtitle();
		Assert.assertEquals(actualtitle, "DD Plus");
		
	}
	
	@Test(priority = 4)
	public void checkurl() {
		
		String actualurl = login.fetchingurl();
		Assert.assertEquals(actualurl, "https://www.facebook.com");
		
	}
	
}
