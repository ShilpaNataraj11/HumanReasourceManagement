package com.orangehrm.utils;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;

public class ExtentReportManager {

	 private static ExtentReports extent;

	    public static ExtentReports getExtentReports() {
	        if (extent == null) {
	            ExtentSparkReporter reporter = new ExtentSparkReporter("./reports/ExtentReport.html");
	            reporter.config().setReportName("OrangeHRM Login Test");
	            reporter.config().setDocumentTitle("Automation Report");

	            extent = new ExtentReports();
	            extent.attachReporter(reporter);
	            extent.setSystemInfo("Tester", "Shilpa");
	        }
	        return extent;
	    }
}
