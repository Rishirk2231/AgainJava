package Automation;

import org.testng.Assert;
import org.testng.annotations.Test;

import BaseClass.baseClass;

public class demoscripts9 extends baseClass{
	
	
	@Test
	public void title() {
		
		String actualtitle = driver.getTitle();
		String expectedtitle = "Google";
		Assert.assertEquals(actualtitle, expectedtitle);
		System.out.println(actualtitle);
		
	}
	
	@Test
	public void url() {
		
		String actualurl = driver.getCurrentUrl();
		String expectedurl = "https://www.google.com/";
		Assert.assertEquals(actualurl, expectedurl);
		System.out.println(actualurl);
		
	}

}
