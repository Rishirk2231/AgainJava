package Grouping;

import org.testng.annotations.Test;

public class class2 {
	
	 @Test(groups = "Smoke")
     public void method2() {
		
		System.out.println(System.currentTimeMillis());
		System.out.println("Method 2");
		
	}
	 
	 @Test(groups = {"Regression","Smoke"})
     public void method6() {
		
		System.out.println(System.currentTimeMillis());
		System.out.println("Method 6");
		
	}

}
