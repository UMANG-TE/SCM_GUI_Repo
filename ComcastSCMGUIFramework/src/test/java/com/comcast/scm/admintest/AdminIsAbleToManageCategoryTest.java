package com.comcast.scm.admintest;

import java.io.IOException;

import org.testng.annotations.Test;

import com.comcast.scm.generic.basetest.BaseClass;
import com.comcast.scm.generic.webdriverutility.WebDriverUtility;
import com.comcast.scm.objectrepositoryutility.LoginPage;
import com.comcast.scm.objectrepositoryutility.ManageCategoryPage;

/**
 * @author UMANG
 * 
 * This file contains the smoke test case for "Admin is able to manage Category module."
 * 
 */
public class AdminIsAbleToManageCategoryTest extends BaseClass {
	
	@Test(groups = "smoke" , retryAnalyzer = com.comcast.scm.generic.listenerutility.RetryListenerImp.class)
	public void manageCategory() throws IOException, InterruptedException
	{
	
		
		/* Read the data from the property file */
		
		//String BROWSER = fLib.getDataFromPropertiesFile("browser");
		String URL = fLib.getDataFromPropertiesFile("url");
		String USERNAME = fLib.getDataFromPropertiesFile("username");
		String PASSWORD = fLib.getDataFromPropertiesFile("password");
		String LGTADM = fLib.getDataFromPropertiesFile("lgtadm");

		
		String categoryName = eLib.getDataFromExcel("ManageCategory", 1, 0);
		String categoryDetails = eLib.getDataFromExcel("ManageCategory", 1, 1);
		
		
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
		
		ManageCategoryPage mgc = new ManageCategoryPage(driver);
		
		mgc.addNewCategory(categoryName, categoryDetails);
		
		Thread.sleep(2000);
		WebDriverUtility wdu = new WebDriverUtility();
		wdu.switchToAlertAndAccept(driver);
		mgc.getLogoutBtn().click();
		driver.quit();
	}
	
	

}
