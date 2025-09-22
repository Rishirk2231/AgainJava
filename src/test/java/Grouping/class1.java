package Grouping;

import org.testng.annotations.Test;

public class class1 {
	
	
	@Test(groups = "Regression")
	public void method1() {
		
		System.out.println(System.currentTimeMillis());
		System.out.println("Method 1");
		
	}
	
	@Test(groups = {"smoke", "sanity"})
	public void method5() {
		
		System.out.println(System.currentTimeMillis());
		System.out.println("Method 5");
		
	}

}
