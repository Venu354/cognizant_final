package com.cognizant.Final_project;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;


public class ReportClass {
	public static  ExtentReports reports;  //to generate reports
	public static ExtentTest test;  //to mention tc in reports
	
	// to generate report
	public static void createReport() {
		reports=new ExtentReports();
		ExtentSparkReporter spark=new ExtentSparkReporter("INB_report.html");
		reports.attachReporter(spark);
		
	}
	
	// to mention test cases in report
	public static void createTest(String name) {
		test=reports.createTest(name);
		
	}
	
	public static void endReport(){
		reports.flush();
	}
	
}
