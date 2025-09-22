package com.comcast.scm.admintest;

import java.io.IOException;

import org.testng.annotations.Test;

import com.comcast.scm.generic.basetest.BaseClass;
import com.comcast.scm.generic.webdriverutility.WebDriverUtility;
import com.comcast.scm.objectrepositoryutility.AddProductsPage;
import com.comcast.scm.objectrepositoryutility.LoginPage;

/**
 * 
 *   @author UMANG
 *   This file contains the smoke test, whether Admin is able to add 
 *   the Retailer or not.
 *   
 *   
 */

public class AdminIsAbleToAddProductsTest extends BaseClass{
	
	@Test(groups = "smoke" , retryAnalyzer = com.comcast.scm.generic.listenerutility.RetryListenerImp.class)
	public void addProducts() throws IOException, InterruptedException
	{
			
		/*   Read data from the properties file		 */
		
		//String BROWSER = fLib.getDataFromPropertiesFile("browser");
		String URL = fLib.getDataFromPropertiesFile("url");
		String USERNAME = fLib.getDataFromPropertiesFile("username");
		String PASSWORD = fLib.getDataFromPropertiesFile("password");
		String LGTADM = fLib.getDataFromPropertiesFile("lgtadm");
		
		/*  Read data from the Excel file  */
		String productName = eLib.getDataFromExcel("AddProducts", 1, 0)+jLib.randomNumber();
		String price = eLib.getDataFromExcel("AddProducts", 1, 1);
		String unitType = eLib.getDataFromExcel("AddProducts", 1, 2);
		String category = eLib.getDataFromExcel("AddProducts", 1, 3);
		String stockManagement = eLib.getDataFromExcel("AddProducts", 1, 4);
		String description = eLib.getDataFromExcel("AddProducts", 1, 5);
		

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
		
		AddProductsPage ap = new AddProductsPage(driver);
		ap.addProduct(productName, price, unitType, category, stockManagement, description);
		
		
		Thread.sleep(2000);
		WebDriverUtility wdu = new WebDriverUtility();
		wdu.switchToAlertAndAccept(driver);
		ap.getLogoutBtn().click();
		driver.quit();
	}
	
	

}
