package ParallelExecute1;

import org.testng.Assert;
import org.testng.SkipException;
import org.testng.annotations.Test;

public class RedClass {
	
	@Test // This is called testNG annotation and will declare without main method
	public void Test1() // Test1
	{
		// Test execution started here
		
		int a = 1, b = 5, c = 6; // here we can change value of a and check results every time
		
		if (a == 1) 
		{
			Assert.assertTrue(b < c); // here true
		} else if (a == 2) 
		{
			Assert.assertTrue(b > c); // here false
		} else if (a == 3) 
		{
			throw new SkipException("Test is skipped"); // here skip
		}
		
		// Test execution ended here
		
	}
	
	@Test // This is called testNG annotation and will declare without main method
	public void Test2()   // Test2
	{
		// Test execution started here
		
		int a = 2, b = 5, c = 6; // here we can change value of a and check results every time
        
		if (a == 1) 
		{
			Assert.assertTrue(b < c); // here true
		} else if (a == 2) 
		{
			Assert.assertTrue(b > c); // here false
		} else if (a == 3) 
		{
			throw new SkipException("Test is skipped"); // here skip
		}
	
		// Test execution ended here
		
	}
	
	@Test // This is called testNG annotation and will declare without main method
	public void Test3()    // Test3
	{
		// Test execution started here
		
		int a = 3, b = 5, c = 6; // here we can change value of a and check results every time
	
		if (a == 1) 
		{
			Assert.assertTrue(b < c); // here true
		} else if (a == 2) 
		{
			Assert.assertTrue(b > c); // here false
		
		} else if (a == 3) 
		{
			throw new SkipException("Test is skipped"); // here skip
		}
		
		// Test execution ended here
		
	}
}
