package com.comcast.scm.admintest;

import java.io.IOException;

import org.testng.annotations.Test;

import com.comcast.scm.generic.basetest.BaseClass;
import com.comcast.scm.generic.fileutility.ExcelUtility;
import com.comcast.scm.generic.fileutility.FileUtility;
import com.comcast.scm.generic.webdriverutility.JavaUtility;
import com.comcast.scm.generic.webdriverutility.WebDriverUtility;
import com.comcast.scm.objectrepositoryutility.AddDistributorPage;
import com.comcast.scm.objectrepositoryutility.LoginPage;



/**
 * 
 * @author UMANG This file contains the smoke test, whether Admin is able to add
 *         the Distributor.
 * 
 * 
 */

public class AdminIsAbleToAddDistributorTest extends BaseClass{
	
	@Test(groups = "smoke" , retryAnalyzer = com.comcast.scm.generic.listenerutility.RetryListenerImp.class)
	public void addDistributor() throws IOException, InterruptedException {
		FileUtility flib = new FileUtility();
		ExcelUtility elib = new ExcelUtility();
		JavaUtility jlib = new JavaUtility();

		/* Read data from the properties file */

		//String BROWSER = flib.getDataFromPropertiesFile("browser");
		String URL = flib.getDataFromPropertiesFile("url");
		String USERNAME = flib.getDataFromPropertiesFile("username");
		String PASSWORD = flib.getDataFromPropertiesFile("password");
		String LGTADM = flib.getDataFromPropertiesFile("lgtadm");

		/* Read data from the Excel file */
		String name = elib.getDataFromExcel("AddDistributor", 1, 0);
		System.out.println(name);
		String email = elib.getDataFromExcel("AddDistributor", 1, 2);
		String phone = elib.getDataFromExcel("AddDistributor", 1, 1) + jlib.randomNumber();
		String address = elib.getDataFromExcel("AddDistributor", 1, 3);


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

		AddDistributorPage ad = new AddDistributorPage(driver);

		ad.addDistributor(name, email, phone, address);
	
		Thread.sleep(2000);
		WebDriverUtility wdu = new WebDriverUtility();
		wdu.switchToAlertAndAccept(driver);
		ad.getLogoutBtn().click();
		driver.quit();
	}

}
