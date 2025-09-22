package com.comcast.scm.admintest;

import java.io.IOException;

import org.testng.annotations.Test;

import com.comcast.scm.generic.basetest.BaseClass;
import com.comcast.scm.objectrepositoryutility.HomePage;
import com.comcast.scm.objectrepositoryutility.LoginPage;

/**
 * 
 * @author UMANG
 * 
 *         This Class contains the smoke test for login to the application as
 *         ADMIN
 * 
 */
public class LoginToAppAsAdminTest extends BaseClass{

	@Test(groups = "smoke" , retryAnalyzer = com.comcast.scm.generic.listenerutility.RetryListenerImp.class)
	public void loginToAppAsAdminTest() throws IOException, InterruptedException {

		/**
		 * 
		 * Creating Object of FileUtility so that we can import data from properties
		 * file via. key value pair various keys are
		 *
		 * @param url
		 * @param username
		 * @param password
		 * @param logintype
		 * 
		 *
		 */

		//String BROWSER = flib.getDataFromPropertiesFile("browser");
		String URL = fLib.getDataFromPropertiesFile("url");
		String USERNAME = fLib.getDataFromPropertiesFile("username");
		String PASSWORD = fLib.getDataFromPropertiesFile("password");
		String LGTADM = fLib.getDataFromPropertiesFile("lgtadm");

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

		Thread.sleep(3000);

		HomePage hp = new HomePage(driver);
		hp.logout();

		driver.quit();
	}

}
