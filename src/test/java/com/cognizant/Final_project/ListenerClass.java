package com.cognizant.Final_project;

	
	import org.openqa.selenium.OutputType;
	import org.openqa.selenium.TakesScreenshot;
	import org.openqa.selenium.WebDriver;
	import org.testng.ITestContext;
	import org.testng.ITestListener;
	import org.testng.ITestResult;
	import org.testng.internal.TestResult;
	import org.testng.internal.annotations.ITest;
	
	import com.aventstack.extentreports.Status;
	
	public class ListenerClass extends HackathonINBTest implements ITestListener{
		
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
			driver=(WebDriver) result.getTestContext().getAttribute("driverName");
		//taking screenshot where we get test failed
			String imgData=((TakesScreenshot) driver).getScreenshotAs(OutputType.BASE64);
			ReportClass.test.addScreenCaptureFromBase64String(imgData);
		}
		
	
		@Override
		public void onFinish(ITestContext context) {
			ReportClass.endReport();
		}
	}

