package Automation;

import org.testng.Assert;
import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;

public class Assertion {


	@Test
	public void demo() {

		//Hard assert

		//Assert.assertTrue(false);  // Giving condition as true but we given false it will throw error
		Assert.assertEquals(10, 10);  // Now giving condition true so it will come but before line it will throw error this line wont come 
		System.out.println("After Assertion...");

	}

	@Test(priority = -2 , description ="First one")
	public void demosoft() {

		SoftAssert s = new SoftAssert();
		s.assertTrue(false);

		//System.out.println("After soft assertion");
		//s.assertAll(); // It gives the output but it shows all one of the failed 

	}


	@Test(priority = -1 , description ="Second one", dependsOnMethods="demosoft")
	public void thirdtest() {

		System.out.println("Third test");

	}

	@Test(priority = 0 , description ="Third one", enabled=false)
	public void fourthtest() {

		System.out.println("Fourth test");

	}

	@Test(priority = 1 , description ="Fourth one", invocationCount=2)
	public void fifthtest() {

		System.out.println("Fifth test");

	}

	@Test(priority = 2 , timeOut=1000)
	public void sixthtest() throws InterruptedException {

		Thread.sleep(3000);
		System.out.println("Sixth test");
	}

}
