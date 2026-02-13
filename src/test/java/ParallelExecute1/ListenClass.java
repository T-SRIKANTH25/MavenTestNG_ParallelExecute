package ParallelExecute1;

import org.testng.ITestContext;
import org.testng.ITestListener;
import org.testng.ITestResult;

public class ListenClass implements ITestListener {

	/*
	 
	 1. ITestListener is an interface in TestNG 
	 2. OnTestStart(ITestResult result), OnFinish(ITestContext context), OnTestFailure(ITestResult result),
	    OnTestSkipped(ITestResult result) these are methods in TestNG
	 
	 */

	public void onTestStart(ITestResult result) {
		System.out.println("Test Started for: "+result.getName()); // when test is started, this is executed
	}

	public void onTestSuccess(ITestResult result) {
		System.out.println("Test Passed for: "+result.getName()); // when test is passed, this is executed
	}

	public void onTestFailure(ITestResult result) {
		System.out.println("Test Failed for: "+result.getName()); // when test fails, this is executed

		/*
		 
		 1. When it is failed it will take screnshots 
		 2. Updating the failure status into the test reports 
		 3. Updating logs
		  
		 */
	}

	public void onTestSkipped(ITestResult result) {
		System.out.println("Test Skipped for: "+result.getName()); // when test is skipped, this is executed
	}

	public void onStart(ITestContext context) {
		System.out.println("Execution Started for: "+context.getName()); // when execution is started, this is executed
	}

	public void onFinish(ITestContext context) {
		System.out.println("Execution Finished for: "+context.getName()); // when test is finished, this is executed
	}
}
