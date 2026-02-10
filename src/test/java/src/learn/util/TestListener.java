package src.learn.util;

import org.openqa.selenium.WebDriver;
import org.testng.ITestContext;
import org.testng.ITestListener;
import org.testng.ITestResult;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;

public class TestListener implements ITestListener {
	private static ExtentReports extent = ExtentManager.getInstance();
	private static ThreadLocal<ExtentTest> testReport = new ThreadLocal<>();
	private static WebDriver driver;

	public static void setDriver(WebDriver webDriver) {
		driver = webDriver;
	}

	public static ExtentTest getTest() {
		return testReport.get();
	}

	@Override
	public void onStart(ITestContext context) {
		System.out.println("===== Test Suite Started: " + context.getName() + " =====");

	}

	@Override
	public void onFinish(ITestContext context) {
		System.out.println("===== Test Suite Finished: " + context.getName() + " =====");
		if (extent != null) {
			extent.flush();
		}
	}

	@Override
	public void onTestStart(ITestResult result) {
		System.out.println(">> Test Started: " + result.getMethod().getMethodName());
		ExtentTest test = extent.createTest(result.getMethod().getMethodName());
		testReport.set(test);
	}

	@Override
	public void onTestSuccess(ITestResult result) {
		System.out.println(">> Test PASSED: " + result.getMethod().getMethodName());
		getTest().pass("Test Passed");
	}

	@Override
	public void onTestFailure(ITestResult result) {
		System.out.println(">> Test FAILED: " + result.getMethod().getMethodName());
		System.out.println("Reason: " + result.getThrowable());
		getTest().fail(result.getThrowable());
	}

	@Override
	public void onTestSkipped(ITestResult result) {
		System.out.println(">> Test SKIPPED: " + result.getMethod().getMethodName());
	}
}
