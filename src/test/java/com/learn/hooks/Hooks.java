package com.learn.hooks;

import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.nio.file.StandardCopyOption;
import java.text.SimpleDateFormat;
import java.time.Duration;

import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;

import com.learn.util.DriverFactory;

import io.cucumber.java.After;
import io.cucumber.java.Before;
import io.cucumber.java.Scenario;
import src.learn.util.ConfigReader;
import src.learn.util.ExtentLogger;
import src.learn.util.ExtentManagerCucumber;
import src.learn.util.TestListener;

public class Hooks {

	@Before
	public void beforeScenario(Scenario scenario) {
		DriverFactory.setDriver();
		TestListener.setDriver(DriverFactory.getDriver());
		DriverFactory.getDriver().manage().window().maximize();
		DriverFactory.getDriver().get(ConfigReader.getProperty("baseUrlSauce"));
		DriverFactory.getDriver().manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		ExtentManagerCucumber.initReport();
		ExtentLogger.startTest(scenario.getName());
	}

	@After
	public void afterScenario(Scenario scenario) {

		if (scenario.isFailed()) {
			ExtentLogger.fail("Scenario failed: " + scenario.getName());
		} else {
			ExtentLogger.pass("Scenario passed successfully.");
		}
		try {
			String screenshotPath = takeScreenshot(scenario.getName());
			ExtentLogger.getTest().addScreenCaptureFromPath(screenshotPath);
		} catch (Exception e) {
			ExtentLogger.fail("Screenshot capture failed: " + e.getMessage());
		}
		ExtentLogger.info("Closing browser...");
		DriverFactory.quitDriver();
		ExtentManagerCucumber.getExtent().flush();
	}

	private String takeScreenshot(String methodName) {
		String timestamp = new SimpleDateFormat("yyyyMMdd_HHmmss").format(new java.util.Date());
		String threadId = String.valueOf(Thread.currentThread().getId());
		WebDriver driver = DriverFactory.getDriver();
		String screenshotDir = System.getProperty("user.dir") + "/test-output/screenshots/";
		String fileName = methodName + "_" + timestamp + "_" + threadId + ".png";
		String screenshotPath = screenshotDir + fileName;

		try {
			// Ensure screenshot directory exists
			Files.createDirectories(Paths.get(screenshotDir));

			// Take screenshot
			File src = ((TakesScreenshot) driver).getScreenshotAs(OutputType.FILE);

			// Copy to destination
			Files.copy(src.toPath(), Paths.get(screenshotPath), StandardCopyOption.REPLACE_EXISTING);

		} catch (IOException e) {
			e.printStackTrace();
		}

		// Return relative path for reporting
		return "./screenshots/" + fileName;
	}
}
