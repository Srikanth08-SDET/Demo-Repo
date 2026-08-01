package testNGExamples;

import org.testng.ITestContext;
import org.testng.ITestListener;
import org.testng.ITestResult;

public class TestExample14 implements ITestListener {

	@Override
	public void onTestStart(ITestResult result) {
		
		System.out.println(result.getName() + "This Test Method Start");
	}

	@Override
	public void onTestSuccess(ITestResult result) {
		System.out.println(result.getName()+ "This Test Method is Success");
		
	}

	@Override
	public void onTestFailure(ITestResult result) {
		System.out.println(result.getName()+ "This Test Methods is Failed");
		
	}

	@Override
	public void onTestSkipped(ITestResult result) {
		System.out.println(result.getName()+ "This Test Method is Skipped");
		
	}

	@Override
	public void onTestFailedButWithinSuccessPercentage(ITestResult result) {
		
	}

	@Override
	public void onStart(ITestContext context) {
		
		System.out.println(context.getName()+ "This Test execution got Started");
		
		// execution pass or fail
		
	}

	@Override
	public void onFinish(ITestContext context) {
		
		System.out.println(context.getName()+ "This Test Execution got finished");
		
		//execution finished or not
		
	}
	
	

}
	