package com.comcast.scm.retailertest;

import java.io.IOException;

import org.testng.annotations.Test;

import com.comcast.scm.generic.basetest.BaseClass;
import com.comcast.scm.objectrepositoryutility.LoginPage;
import com.comcast.scm.objectrepositoryutility.NewOrderByRetailerPage;

public class RetailerIsAbleToPlaceNewOrderTest extends BaseClass{
	
	@Test(groups = "smoke" , retryAnalyzer = com.comcast.scm.generic.listenerutility.RetryListenerImp.class)
	public void retailerIsAbleToPlaceNewOrderTest() throws IOException, InterruptedException
	{
		
		
		/* Read data from the properties file */
		
		//String BROWSER = flib.getDataFromPropertiesFile("browser");
		String URL = fLib.getDataFromPropertiesFile("url");
	
		/* Read data from the Excel file */
		
		String USERNAME = eLib.getDataFromExcel("AddRetailers", 10, 3);
		String PASSWORD = eLib.getDataFromExcel("AddRetailers", 10, 4);
		String LGTRTL = eLib.getDataFromExcel("AddRetailers", 10, 5);
		String qty1 = eLib.getDataFromExcel("NewOrder", 1, 0);
		String qty2 = eLib.getDataFromExcel("NewOrder", 1, 1);
		String qty3 = eLib.getDataFromExcel("NewOrder", 1, 2);
		
		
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

		lp.loginAsAdmin(URL, USERNAME, PASSWORD, LGTRTL);
		
		NewOrderByRetailerPage no = new NewOrderByRetailerPage(driver);
		no.addNewOrder(qty1, qty2, qty3);
	}

}
