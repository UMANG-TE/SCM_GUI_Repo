package com.comcast.scm.generic.basetest;

import java.io.IOException;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.annotations.AfterClass;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.AfterSuite;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeSuite;

import com.comcast.scm.generic.databaseutility.DataBaseUtility;
import com.comcast.scm.generic.fileutility.ExcelUtility;
import com.comcast.scm.generic.fileutility.FileUtility;
import com.comcast.scm.generic.fileutility.UtilityClassObject;
import com.comcast.scm.generic.webdriverutility.JavaUtility;

public class BaseClass {
	
	public FileUtility fLib = new FileUtility();
	public ExcelUtility eLib = new ExcelUtility();
	public JavaUtility jLib = new JavaUtility();
	public DataBaseUtility dbLib = new DataBaseUtility();
	public static WebDriver driver = null;
	public static WebDriver sdriver = null;
	
	
	@BeforeSuite(groups = {"smokeTest","regressionTest"})
	public void configBS()
	{
		System.out.println("=============Connect to DB , Report Config================");
	}
	
	
	//@Parameters("BROWSER")
	@BeforeClass(groups = {"smokeTest","regressionTest"})
	public void configBC() throws IOException
	{
		System.out.println("============  Launch the BROWSER=================");
		//String BROWSER = fLib.getDataFromPropertiesFile("browser");
			//browser; when @Parameter is used.
		
		/**
		 * 
		 * using if else case we can select which browser we want to use to execute out
		 * test case.
		 * 
		 * it will compare the browser name from the properties file and execute the
		 * webdriver of that respective browser.
		 * 
		 */
		
		String BROWSER = System.getProperty("browser", fLib.getDataFromPropertiesFile("browser"));
		
		if(BROWSER.equals("Chrome"))
		{
			driver = new ChromeDriver();
		}
		else if(BROWSER.equals("Firefox"))
		{
			driver = new FirefoxDriver();
		}
		else if(BROWSER.equals("Edge"))
		{
			driver = new EdgeDriver();
		}
		else
		{
			driver = new ChromeDriver();
		}
		
		sdriver = driver;
		UtilityClassObject.setDriver(driver);
		
	}
	
	
	
	@BeforeMethod(groups = {"smokeTest","regressionTest"})
	public void configBM() throws IOException
	{
		
	}
	
	
	@AfterMethod(groups = {"smokeTest","regressionTest"})
	public void configAM()
	{
		
		
	}
	
	@AfterClass(groups = {"smokeTest","regressionTest"})
	public void configAC()
	{
		System.out.println("=============Close the BROWSER===================");
		driver.quit();
	}
	
	@AfterSuite(groups = {"smokeTest","regressionTest"})
	public void configAS()
	{
		System.out.println("==============Close DB  , Report backUP==================");
	}

}
