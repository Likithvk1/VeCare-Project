package com.crm.VeCare.GenericLibrary;

import java.io.File;
import java.io.IOException;

import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.testng.ITestContext;
import org.testng.ITestListener;
import org.testng.ITestResult;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.Status;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;
import com.aventstack.extentreports.reporter.configuration.Theme;
import com.google.common.io.Files;

public class ListenerImplementation extends BaseClass implements ITestListener {
	ExtentReports report;
	ExtentTest test;

	@Override
	public void onTestStart(ITestResult result) {
		String methodname = result.getName();
		test=report.createTest(methodname);
	}

	@Override
	public void onTestSuccess(ITestResult result) {
		String methodname = result.getName();
		test.log(Status.PASS, methodname+"passed");
	}

	@Override
	public void onTestFailure(ITestResult result) {
		String name = result.getName();
		TakesScreenshot t=(TakesScreenshot)driver;
		File src = t.getScreenshotAs(OutputType.FILE);
		File f=new File("C:\\Users\\likit\\eclipse-workspace\\project\\com.crm.VeCare\\screenshots\\"+name+".png");
		try {
			Files.copy(src, f);
		} catch (IOException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
	}

	@Override
	public void onTestSkipped(ITestResult result) {
		String methodname = result.getName();
		test.log(Status.SKIP, methodname+"skipped");
	}

	@Override
	public void onTestFailedButWithinSuccessPercentage(ITestResult result) {
		// TODO Auto-generated method stub
		ITestListener.super.onTestFailedButWithinSuccessPercentage(result);
	}

	@Override
	public void onTestFailedWithTimeout(ITestResult result) {
		// TODO Auto-generated method stub
		ITestListener.super.onTestFailedWithTimeout(result);
	}

	@Override
	public void onStart(ITestContext context) {
		JavaUtility jutil=new JavaUtility();
		String timestamp = jutil.getDateAndTime("dd-MM-YYYY  hh-mm-ss");
		ExtentSparkReporter reporter=new ExtentSparkReporter("C:\\Users\\likit\\eclipse-workspace\\project\\com.crm.VeCare\\ExtentReports"+timestamp+".html");
		reporter.config().setDocumentTitle("Vecare Report");
		reporter.config().setReportName("Execution report");
		reporter.config().setTheme(Theme.DARK);
		
		ExtentReports report = new ExtentReports();
	    report.attachReporter(reporter);
	    
	    report.setSystemInfo("url", "http://localhost:8888");
	    report.setSystemInfo("os", "windows");
	    report.setSystemInfo("browser", "chrome");
	    report.setSystemInfo("Test Engineer", "likith");
		
	}

	@Override
	public void onFinish(ITestContext context) {
		// TODO Auto-generated method stub
		ITestListener.super.onFinish(context);
	}

}
