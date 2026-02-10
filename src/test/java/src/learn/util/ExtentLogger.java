package src.learn.util;

import com.aventstack.extentreports.ExtentTest;

public class ExtentLogger {
	private static ThreadLocal<ExtentTest> test = new ThreadLocal<>();

	public static void startTest(String name) {
		test.set(ExtentManagerCucumber.getExtent().createTest(name));
	}

	public static ExtentTest getTest() {
		return test.get();
	}

	public static void info(String msg) {
		getTest().info(msg);
	}

	public static void pass(String msg) {
		getTest().pass(msg);
	}

	public static void fail(String msg) {
		getTest().fail(msg);
	}
}
