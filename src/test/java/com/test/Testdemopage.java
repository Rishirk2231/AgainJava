package com.test;

import org.testng.Assert;
import org.testng.annotations.Test;

import Baseclass.baseclassdemo;

public class Testdemopage extends baseclassdemo{


	@Test(priority = 0)
	public void clickfunction() {

		dm.linkclick();

	}

	public void textcheck() {

		boolean b = dm.urls();
		Assert.assertTrue(b);
		System.out.println(b);

	}

	@Test(priority = 1)
	public void fdrop() {

		dm.firstdropdown();

	}

	@Test(priority = 2)
	public void ldrop() {

		dm.lastdropdown();

	}

	@Test(priority = 3)
	public void buttons() {

		dm.buttons();
	}

	@Test(priority = 4)
	public void tables() {

      dm.tables();

	}

}
