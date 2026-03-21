package reporting;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;

public class ExtentManager {

    public static ExtentReports getReporter() {

        ExtentSparkReporter reporter =
                new ExtentSparkReporter("reports/ExtentReport.html");

        ExtentReports extent = new ExtentReports();

        extent.attachReporter(reporter);

        return extent;
    }
}