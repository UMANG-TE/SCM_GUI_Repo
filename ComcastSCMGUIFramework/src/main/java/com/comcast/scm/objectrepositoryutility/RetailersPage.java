package com.comcast.scm.objectrepositoryutility;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

/**
	 * @author UMANG
	 * 
	 * This class contains View Retailers page elements like edit details,
	 *  radio button to select, Logout and Delete button.
	 *  
	 *   
	 */


public class RetailersPage {
	
	
	/* Step 1 : Create separate java class.
	 * 
	 * Step 2 : Object Creation
	 * 
	 */
 
	WebDriver driver;
	public RetailersPage(WebDriver driver)
	{
		this.driver = driver;
		PageFactory.initElements(driver, this);
	}
	
	@FindBy(xpath = "//input[@type = 'checkbox']")
	private WebElement allCheckBoxBtn;
	
}
