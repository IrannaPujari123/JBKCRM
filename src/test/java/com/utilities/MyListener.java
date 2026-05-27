package com.utilities;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.testng.ITestContext;
import org.testng.ITestListener;
import org.testng.ITestResult;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.Status;

public class MyListener implements ITestListener {

	Logger log = LogManager.getLogger(MyListener.class);
	public ExtentReports reports;
	public ExtentTest test;

	@Override
	public void onStart(ITestContext context) {
		log.info("Test Suite Execution Started " + context.getName());
		reports = MyReport.report();
	}

	@Override
	public void onTestStart(ITestResult result) {
		log.info("Test Case Execution Started " + result.getName());
		test = reports.createTest(result.getName());
	}

	@Override
	public void onTestSuccess(ITestResult result) {
		log.info("Test Case Passed " + result.getName());
		test.log(Status.PASS, "Test Case is Pass "+result.getName());
	}

	@Override
	public void onTestFailure(ITestResult result) {

		String SS=null;
		log.info("Test Case got failed " + result.getName());
		test.log(Status.FAIL, "Test Case is failed "+result.getName());
		try {
			SS = MyScreenShots.getInstance(result.getName());
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		test.addScreenCaptureFromPath(SS);
	}

	@Override
	public void onTestSkipped(ITestResult result) {
		log.info("Test Case Skipped " + result.getName());
	}

	@Override
	public void onFinish(ITestContext context) {
		log.info("Test suite Execution Completed " + context.getName());
		reports.flush();
	}

}
