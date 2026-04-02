package reporting;

import org.testng.ITestContext;
import org.testng.ITestListener;
import org.testng.ITestResult;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;

public class ExtentListener implements ITestListener {

    // ✅ Initialize directly (fix for empty report issue)
    private static ExtentReports extent = ExtentManager.getReporter();

    @Override
    public void onStart(ITestContext context) {
        System.out.println("🚀 Extent Report Started");
    }

    @Override
    public void onTestStart(ITestResult result) {
        ExtentTest test = extent.createTest(result.getMethod().getMethodName());
        ExtentTestManager.setTest(test);

        test.info("🚀 Test Started: " + result.getMethod().getMethodName());
    }

    @Override
    public void onTestSuccess(ITestResult result) {
        ExtentTestManager.getTest().pass("Test Passed ✅");
    }

    @Override
    public void onTestFailure(ITestResult result) {
        ExtentTestManager.getTest().fail("Test Failed ❌");
        ExtentTestManager.getTest().fail(result.getThrowable());
    }

    @Override
    public void onTestSkipped(ITestResult result) {
        ExtentTestManager.getTest().skip("Test Skipped ⚠️");
    }

    @Override
    public void onFinish(ITestContext context) {
        extent.flush();   // ✅ VERY IMPORTANT
        System.out.println("📊 Extent Report Generated");
    }
}