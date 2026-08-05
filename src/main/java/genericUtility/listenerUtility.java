package genericUtility;

import java.io.File;
import java.io.IOException;

import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.io.FileHandler;
import org.testng.ITestContext;
import org.testng.ITestListener;
import org.testng.ITestResult;

public class listenerUtility extends BaseClass implements ITestListener {
	
	// Helper method to create screenshot directory if it doesn't exist
	private void createScreenshotDirectory() {
		File screenshotDir = new File("./screenshots/");
		if (!screenshotDir.exists()) {
			screenshotDir.mkdirs();
			System.out.println("Screenshots directory created.");
		}
	}
	
	// Helper method to capture screenshot
	private void captureScreenshot(String testName) {
		if (driver == null) {
			System.out.println("Driver is null. Cannot capture screenshot for: " + testName);
			return;
		}
		
		createScreenshotDirectory();
		String screenshotPath = "./screenshots/" + testName + ".png";
		try {
			TakesScreenshot ts = (TakesScreenshot) driver;
			File source = ts.getScreenshotAs(OutputType.FILE);
			FileHandler.copy(source, new File(screenshotPath));
			System.out.println("Screenshot captured: " + screenshotPath);
		} catch (IOException e) {
			System.out.println("Failed to capture screenshot for test: " + testName);
			e.printStackTrace();
		} catch (ClassCastException e) {
			System.out.println("Driver does not support screenshot capability: " + testName);
			e.printStackTrace();
		}
	}

	@Override
	public void onTestStart(ITestResult result) {
		System.out.println("Test Started: " + result.getName());
	}

	@Override
	public void onTestSuccess(ITestResult result) {
		System.out.println("Test Passed: " + result.getName());
	}

	@Override
	public void onTestFailure(ITestResult result) {
		System.out.println("Test Failed: " + result.getName());
		captureScreenshot(result.getName());
	}

	@Override
	public void onTestSkipped(ITestResult result) {
		System.out.println("Test Skipped: " + result.getName());
	}

	@Override
	public void onTestFailedButWithinSuccessPercentage(ITestResult result) {
		System.out.println("Test Failed but within success percentage: " + result.getName());
	}

	@Override
	public void onStart(ITestContext context) {
		System.out.println("Test Suite Started: " + context.getName());
	}

	@Override
	public void onFinish(ITestContext context) {
		System.out.println("Test Suite Finished: " + context.getName());
	}
}