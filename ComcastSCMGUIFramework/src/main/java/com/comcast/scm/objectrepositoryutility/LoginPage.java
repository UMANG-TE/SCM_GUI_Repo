package com.comcast.scm.objectrepositoryutility;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import com.comcast.scm.generic.webdriverutility.WebDriverUtility;


/**
 * 
 * @author UMANG
 * 
 * This class contains Login page elements and bussiness library like Login.
 */

public class LoginPage extends WebDriverUtility{
	
	/* Rule 1 : Create a separate java class */
 	/* Rule 2 : Object creation  */
	
	WebDriver driver;
	public LoginPage(WebDriver driver)
	{
		this.driver = driver;
		PageFactory.initElements(driver, this);
	}
	
	@FindBy(id = "login:username")
	private WebElement usernameEdt;
	
	@FindBy(id = "login:password")
	private WebElement passwordEdt;
	
	@FindBy(id = "login:type")
	private WebElement LoginTypeDD;
	
	@FindBy(className = "submit_button")
	private WebElement loginBtn;
	
	
	
	// Rule 4 : Object Encasulation
	
	
	public WebElement getUsernameEdt() {
		return usernameEdt;
	}


	public WebElement getPasswordEdt() {
		return passwordEdt;
	}


	public WebElement getLoginTypeDD() {
		return LoginTypeDD;
	}


	public WebElement getLoginBtn() {
		return loginBtn;
	}

	
	//Step 5 : provide Action
	
	/**
	 * 
	 * Login to the application based on URL, USERNAME, PASSWORD and LOGINTYPE
	 * 
	 * this method is created for loginAsAdmin
	 * 
	 * @param url
	 * @param username
	 * @param password
	 * @param logintype
	 */
	
	
	public void loginAsAdmin(String url, String username, String password, String logintype)
	{
		waitForPageToLoad(driver);
		driver.get(url);
		driver.manage().window().maximize();
		usernameEdt.sendKeys(username);
		passwordEdt.sendKeys(password);
		select(LoginTypeDD, logintype);
		loginBtn.click();
	}
	
	/**
	 *Login to the application based on URL, USERNAME, PASSWORD and LOGINTYPE
	 * 
	 * this method is created for loginAsManufacturer
	 * 
	 * @param url
	 * @param username
	 * @param password
	 * @param logintype
	 */
	
	public void loginAsManufacturer(String url, String username, String password, String logintype)
	{
		waitForPageToLoad(driver);
		driver.get(url);
		driver.manage().window().maximize();
		usernameEdt.sendKeys(username);
		passwordEdt.sendKeys(password);
		select(LoginTypeDD, logintype);
		loginBtn.click();
	}
	
	
	/**
	 * Login to the application based on URL, USERNAME, PASSWORD and LOGINTYPE
	 * 
	 * this method is created for loginAsRetailer
	 * 
	 * @param url
	 * @param username
	 * @param password
	 * @param logintype
	 * 
	 */
	
	public void loginAsRetailer(String url, String username, String password, String logintype)
	{
		waitForPageToLoad(driver);
		driver.get(url);
		driver.manage().window().maximize();
		usernameEdt.sendKeys(username);
		passwordEdt.sendKeys(password);
		select(LoginTypeDD, logintype);
		loginBtn.click();
	}

}
