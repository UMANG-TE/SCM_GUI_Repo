package com.comcast.scm.admintest;

import java.io.IOException;

import org.testng.annotations.Test;

import com.comcast.scm.generic.basetest.BaseClass;
import com.comcast.scm.generic.fileutility.ExcelUtility;
import com.comcast.scm.generic.fileutility.FileUtility;
import com.comcast.scm.generic.webdriverutility.JavaUtility;
import com.comcast.scm.generic.webdriverutility.WebDriverUtility;
import com.comcast.scm.objectrepositoryutility.AddManufacturerPage;
import com.comcast.scm.objectrepositoryutility.LoginPage;

/**
 * 
 *@author UMANG
 *   This file contains the smoke test, whether Admin is able to add 
 *   the Retailer or not.
 *   
 *   
 */


public class AdminIsAbleToAddManufacturerTest extends BaseClass{
	
	@Test(groups = "smoke" , retryAnalyzer = com.comcast.scm.generic.listenerutility.RetryListenerImp.class)
	public void addManufacturer() throws InterruptedException, IOException{
	{
		FileUtility flib = new FileUtility();
		ExcelUtility elib = new ExcelUtility();
		JavaUtility jlib = new JavaUtility();
		
		/*   Read data from the properties file		 */
		
		//String BROWSER = flib.getDataFromPropertiesFile("browser");
		String URL = flib.getDataFromPropertiesFile("url");
		String USERNAME = flib.getDataFromPropertiesFile("username");
		String PASSWORD = flib.getDataFromPropertiesFile("password");
		String LGTADM = flib.getDataFromPropertiesFile("lgtadm");
		
		/*  Read data from the Excel file  */
		int x = jlib.randomNumber();
		String name = elib.getDataFromExcel("AddManufacturer", 1, 0) ;
		String phone = elib.getDataFromExcel("AddManufacturer", 1, 1);
		String email = elib.getDataFromExcel("AddManufacturer", 1, 2);
		String username = elib.getDataFromExcel("AddManufacturer", 1, 3)+ x;
		System.out.println(username);
		String password = elib.getDataFromExcel("AddManufacturer", 1, 4)+ x;
		System.out.println(password);

		/**
		 * 
		 * Creating Object of the login page so that we can use the function
		 * "loginAsAdmin" with the arguments
		 * 
		 * @param url
		 * @param username
		 * @param password
		 * @param logintype 
		 */
		LoginPage lp = new LoginPage(driver);

		lp.loginAsAdmin(URL, USERNAME, PASSWORD, LGTADM);
		
		
		AddManufacturerPage am = new AddManufacturerPage(driver);
		am.addManufacturer(name, phone, email, username, password);
		
		Thread.sleep(2000);
		WebDriverUtility wdu = new WebDriverUtility();
		wdu.switchToAlertAndAccept(driver);
		am.getLogoutBtn().click();
		driver.quit();
	}
	
	
	}
}
