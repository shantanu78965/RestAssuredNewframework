
package com.api.automation.reports;
import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;

public class ExtentReportManager {

    private static ExtentReports extent;

    private static ThreadLocal<ExtentTest> extentTest = new ThreadLocal<>();

    // Report initialize karega
    public static void initializeReport() {

        if (extent == null) {

            ExtentSparkReporter sparkReporter =
                    new ExtentSparkReporter("test-output/ExtentReport.html");

            extent = new ExtentReports();

            extent.attachReporter(sparkReporter);

            extent.setSystemInfo("Project", "Rest Assured API Automation");
            extent.setSystemInfo("Framework", "Rest Assured + TestNG");
            extent.setSystemInfo("Language", "Java");
        }
    }

    // Har test ke liye report entry create karega
    public static void createTest(String testName) {

        ExtentTest test = extent.createTest(testName);

        extentTest.set(test);
    }

    // Current test ka report object return karega
    public static ExtentTest getTest() {

        return extentTest.get();
    }

    // Report save karega
    public static void flushReport() {

        if (extent != null) {
            extent.flush();
        }
    }
}
