package listeners;

import org.openqa.selenium.WebDriver;
import org.testng.ITestContext;
import org.testng.ITestListener;
import org.testng.ITestResult;

import core.BaseTest;
import utils.ScreenshotUtil;

public class TestListener implements ITestListener {

    // 🔹 Test Start
    @Override
    public void onTestStart(ITestResult result) {
        System.out.println("========== TEST STARTED ==========");
        System.out.println("Test Name: " + result.getName());
        System.out.println("Class Name: " + result.getTestClass().getName());
    }

    // 🔹 Test Success
    @Override
    public void onTestSuccess(ITestResult result) {
        System.out.println("========== TEST PASSED ==========");
        System.out.println("Test Name: " + result.getName());
    }

    // 🔴 Test Failure (Screenshot here)
    @Override
    public void onTestFailure(ITestResult result) {

        System.out.println("========== TEST FAILED ==========");
        System.out.println("Test Name: " + result.getName());

        // Print exception
        System.out.println("Reason: " + result.getThrowable());

        // Get driver
        WebDriver driver = BaseTest.getDriver();

        // Take screenshot
        String path = ScreenshotUtil.takeScreenshot(driver, result.getName());

        System.out.println("Screenshot saved at: " + path);
    }

    // ⚠️ Test Skipped
    @Override
    public void onTestSkipped(ITestResult result) {
        System.out.println("========== TEST SKIPPED ==========");
        System.out.println("Test Name: " + result.getName());
        System.out.println("Reason: " + result.getThrowable());
    }

    // 🔄 Before all tests start
    @Override
    public void onStart(ITestContext context) {
        System.out.println("=================================");
        System.out.println("TEST SUITE STARTED: " + context.getName());
        System.out.println("=================================");
    }

    // 🔚 After all tests complete
    @Override
    public void onFinish(ITestContext context) {
        System.out.println("=================================");
        System.out.println("TEST SUITE FINISHED: " + context.getName());
        System.out.println("=================================");
    }
}