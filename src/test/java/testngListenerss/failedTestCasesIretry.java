package testngListenerss;

import org.testng.Assert;
import org.testng.annotations.Test;

public class failedTestCasesIretry {
	
	@Test
	public void method1() {
		
		Assert.assertTrue(false);
		
	}
	
	@Test
	public void method2() {
		
		Assert.assertTrue(true);
		
	}
	
	@Test
	public void method3() {
		
		Assert.assertTrue(false);
		
	}
	
	//(retryAnalyzer = failediretrylisteners.class)  --> For test annotation for Iretryanalyzer

}
