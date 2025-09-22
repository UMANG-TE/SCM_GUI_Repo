package com.comcast.scm.admintest;

import java.io.IOException;

import org.testng.annotations.Test;

import com.comcast.scm.generic.basetest.BaseClass;
import com.comcast.scm.generic.webdriverutility.WebDriverUtility;
import com.comcast.scm.objectrepositoryutility.AddRetailersPage;
import com.comcast.scm.objectrepositoryutility.LoginPage;

/**
 * 
 *@author UMANG
 *   This file contains the smoke test, whether Admin is able to add 
 *   the Retailer or not.
 *   
 *   
 */

public class AdminIsAbleToAddRetailerTest extends BaseClass {
	
	@Test(groups = "smoke" , retryAnalyzer = com.comcast.scm.generic.listenerutility.RetryListenerImp.class)
	public void adminIsAbleToAddRetailerTest() throws IOException, InterruptedException
	{
		
		
		/*   Read data from the properties file		 */
		
		//String BROWSER = flib.getDataFromPropertiesFile("browser");
		String URL = fLib.getDataFromPropertiesFile("url");
		String USERNAME = fLib.getDataFromPropertiesFile("username");
		String PASSWORD = fLib.getDataFromPropertiesFile("password");
		String LGTADM = fLib.getDataFromPropertiesFile("lgtadm");
		
		/*  Read data from the Excel file  */
		
		
		int x = jLib.randomNumber();
		
		String username = eLib.getDataFromExcel("AddRetailers", 1, 0) + x;
		System.out.println(username);
		String password = eLib.getDataFromExcel("AddRetailers", 1, 1) + x;
		System.out.println(password);
		String value = eLib.getDataFromExcel("AddRetailers", 1, 2);
		//System.out.println(areaCode);
		String phone = eLib.getDataFromExcel("AddRetailers", 1, 3);
		String email = eLib.getDataFromExcel("AddRetailers", 1, 4);
		String address = eLib.getDataFromExcel("AddRetailers", 1, 5);
		
		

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
		
		AddRetailersPage ar = new AddRetailersPage(driver);
		ar.addRetailer(username, password, value, phone, email, address);
		Thread.sleep(2000);
		WebDriverUtility wdu = new WebDriverUtility();
		wdu.switchToAlertAndAccept(driver);
		ar.getLogoutBtn().click();
		driver.quit();
	}
	
	

}
