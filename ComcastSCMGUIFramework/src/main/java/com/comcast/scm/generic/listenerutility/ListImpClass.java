package com.comcast.scm.generic.listenerutility;

import java.util.Date;

import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.testng.ISuite;
import org.testng.ISuiteListener;
import org.testng.ITestListener;
import org.testng.ITestResult;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.Status;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;
import com.aventstack.extentreports.reporter.configuration.Theme;
import com.comcast.scm.generic.basetest.BaseClass;
import com.comcast.scm.generic.fileutility.UtilityClassObject;

	
public class ListImpClass implements ITestListener, ISuiteListener

	{
		
		public ExtentSparkReporter spark;
		public static ExtentReports report;
		public static ExtentTest test;
		
		WebDriver driver;
		public void onStart(ISuite suite)
		{
			System.out.println("Report Configuration");
			
			// Spark Report COnfig
			String time = new Date().toString().replace(" ", "_").replace(":", "_");
					ExtentSparkReporter spark = new ExtentSparkReporter("./AdvanceReport/report"+time+".html");
					spark.config().setDocumentTitle("CRM Test Suite Results");
					spark.config().setReportName("CRM Report");
					spark.config().setTheme(Theme.DARK);
					
					//add Env information and create test
					
					report = new ExtentReports();
					report.attachReporter(spark);
					report.setSystemInfo("OS", "Windows-10");
					report.setSystemInfo("BROWSER", "CHROME-100");
		}
		
		
		public void onFinish(ISuite suite)
		{
			System.out.println("Report Backup");
			report.flush();
		}
		
		public void onTestStart(ITestResult result)
		{
			System.out.println("===============>" + result.getMethod().getMethodName()+">=============START==========");
			test = report.createTest(result.getMethod().getMethodName());
			UtilityClassObject.setTest(test);
			test.log(Status.INFO, result.getMethod().getMethodName()+"===> STARTED <===");
		}
		
		public void onTestSuccess(ITestResult result)
		{
			System.out.println("===============>" + result.getMethod().getMethodName()+">=============END==========");
			test.log(Status.PASS, result.getMethod().getMethodName()+"====> COMPLETED <=======");
		}
		
		public void onTestFailure(ITestResult result)
		{
			test.log(Status.FAIL, result.getMethod().getMethodName()+"====> FAILED <=======");

			String testName = result.getMethod().getMethodName();
			
			TakesScreenshot tks = (TakesScreenshot) BaseClass.sdriver;
			String src = tks.getScreenshotAs(OutputType.BASE64);
			String time = new Date().toString().replace(" ", "_").replace(":", "_");
			test.addScreenCaptureFromBase64String(src, testName+"_"+time);
		}
		
		public void onTestSkipped(ITestResult result)
		{
			test.log(Status.SKIP, result.getMethod().getMethodName()+"====> SKIPPED <=======");
		}
		
		public void onTestFailed(ITestResult result)
		{
			test.log(Status.FAIL, result.getMethod().getMethodName()+"====> FailedButWithinSuccessPercentage <=======");
		}
			

}
