

package com.api.automation.listeners;

import org.testng.ITestContext;
import org.testng.ITestListener;
import org.testng.ITestResult;

import com.api.automation.reports.ExtentReportManager;
import com.api.automation.utils.LoggerUtility;

public class TestListener implements ITestListener {

    @Override
    public void onStart(ITestContext context) {

        ExtentReportManager.initializeReport();

        LoggerUtility.info("Test Suite Started");

    }

    @Override
    public void onTestStart(ITestResult result) {

        String testName = result.getMethod().getMethodName();

        ExtentReportManager.createTest(testName);

        ExtentReportManager.getTest()
                .info("Test Execution Started");

        LoggerUtility.info("Test Started: " + testName);

    }

    @Override
    public void onTestSuccess(ITestResult result) {

        String testName = result.getMethod().getMethodName();

        ExtentReportManager.getTest()
                .pass("Test Passed Successfully");

        LoggerUtility.info("Test Passed: " + testName);

    }

    @Override
    public void onTestFailure(ITestResult result) {

        String testName = result.getMethod().getMethodName();

        ExtentReportManager.getTest()
                .fail("Test Failed");

        ExtentReportManager.getTest()
                .fail(result.getThrowable());

        LoggerUtility.error("Test Failed: " + testName);

        LoggerUtility.error(result.getThrowable().toString());

    }

    @Override
    public void onTestSkipped(ITestResult result) {

        String testName = result.getMethod().getMethodName();

        ExtentReportManager.getTest()
                .skip("Test Skipped");

        LoggerUtility.warn("Test Skipped: " + testName);

    }

    @Override
    public void onFinish(ITestContext context) {

        ExtentReportManager.flushReport();

        LoggerUtility.info("Test Suite Finished");

    }
}
