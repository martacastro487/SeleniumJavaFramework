package listeners;

import org.testng.ISuite;
import org.testng.ISuiteListener;
import org.testng.ITestListener;
import org.testng.ITestResult;

public class TestNGListeners implements ITestListener, ISuiteListener {

	@Override
	public void onTestStart(ITestResult result) {
		System.out.println("******* Test Started:" + result.getName());
	}

	@Override
	public void onTestSuccess(ITestResult result) {
		System.out.println("******* Test is successful:" + result.getName());
	}

	@Override
	public void onTestFailure(ITestResult result) {
		System.out.println("******* Test failed:" + result.getName());
	}

	@Override
	public void onTestSkipped(ITestResult result) {
		System.out.println("******* Test skipped:" + result.getName());
	}

	@Override
	public void onTestFailedButWithinSuccessPercentage(ITestResult result) {

	}

	public void onStart(ITestResult context) {

	}

	public void onFinish(ITestResult context) {
		System.out.println("******* Test completed:" + context.getName());
	}

	@Override
	public void onStart(ISuite suite) {

	}

	@Override
	public void onFinish(ISuite suite) {

	}

}
