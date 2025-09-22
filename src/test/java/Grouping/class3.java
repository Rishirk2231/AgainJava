package Grouping;

import org.testng.annotations.Test;

public class class3 {
	
	@Test(groups = "sanity")
	public void method3() {
		
		System.out.println(System.currentTimeMillis());
		System.out.println("Method 3");
		
	}
	
	@Test(groups = {"Regression", "sanity"})
    public void method4() {
		
		System.out.println(System.currentTimeMillis());
		System.out.println("Method 4");
		
	}
	

}
