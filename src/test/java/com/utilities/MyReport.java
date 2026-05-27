package com.utilities;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;
import com.aventstack.extentreports.reporter.configuration.Theme;

public class MyReport {

	public static ExtentReports report() {
		String path = System.getProperty("user.dir") + "\\Report\\MyReport.html";
		ExtentSparkReporter sparkReporter = new ExtentSparkReporter(path);
		sparkReporter.config().setDocumentTitle("Automation Report");
		sparkReporter.config().setReportName("Regression Testing");
		sparkReporter.config().setTheme(Theme.DARK);

		ExtentReports report = new ExtentReports();
		report.setSystemInfo("Tester Name", "Iranna");
		report.setSystemInfo("Environment", "QA");
		report.setSystemInfo("Opearting System", "Window");
		report.setSystemInfo("Device", "Mac");
		report.attachReporter(sparkReporter);

		return report;
	}
}
