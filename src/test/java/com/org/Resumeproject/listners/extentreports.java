package com.org.Resumeproject.listners;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;

public class extentreports {
	public ExtentReports extentreoprt() {
	
	ExtentReports extent=new ExtentReports();
	ExtentSparkReporter spark=new ExtentSparkReporter("reports.html");
	spark.config().setReportName("spicejet automation");
	spark.config().setDocumentTitle("Automation testing ");
	extent.setSystemInfo("tester","Tarun Yegireddy");
extent.attachReporter(spark);
return extent;
}
}
