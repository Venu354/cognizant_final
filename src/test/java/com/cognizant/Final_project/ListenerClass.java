package com.cognizant.Final_project;

import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.testng.ITestContext;
import org.testng.ITestListener;
import org.testng.ITestResult;
import org.openqa.selenium.io.FileHandler; // Import for FileHandler

import com.aventstack.extentreports.Status;

public class ListenerClass implements ITestListener{
	
	// Assuming ReportClass is a utility class for Extent Reports
	
	@Override
	public void onStart(ITestContext context) {
		ReportClass.createReport();
	}
	
	@Override
	public void onTestStart(ITestResult result) {
		ReportClass.createTest(result.getMethod().getMethodName());
	}
	
	@Override
	public void onTestSuccess(ITestResult result) {
		ReportClass.test.log(Status.PASS, "This test pass");
	}
    
	@Override
	public void onTestFailure(ITestResult result) {
		ReportClass.test.log(Status.FAIL, "This test failed");
        
        // 1. Retrieve the WebDriver using the correct, consistent key "WebDriver"
        WebDriver driver = (WebDriver) result.getTestContext().getAttribute("WebDriver");
        
        // 2. Perform a null check before attempting to cast/use the driver
        if (driver != null) {
            try {
                // taking screenshot where we get test failed
                String imgData = ((TakesScreenshot) driver).getScreenshotAs(OutputType.BASE64);
                ReportClass.test.addScreenCaptureFromBase64String(imgData);
            } catch (Exception e) {
                // Handle case where driver cannot take screenshot
                System.err.println("Error taking screenshot in listener: " + e.getMessage());
            }
        } else {
            System.err.println("WebDriver is null in Listener. Cannot capture screenshot.");
        }
	}
	

	@Override
	public void onFinish(ITestContext context) {
		ReportClass.endReport();
	}
}



