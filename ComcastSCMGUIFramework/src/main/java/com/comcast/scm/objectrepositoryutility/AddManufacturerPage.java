package com.comcast.scm.objectrepositoryutility;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import com.comcast.scm.generic.webdriverutility.WebDriverUtility;

/**
 * @author UMANG
 * 
 *         This class contains the Add Manufacturer page elements and business
 *         library to add a new Manufacturer
 * 
 */

public class AddManufacturerPage extends WebDriverUtility {

	/*
	 * Rule 1 : Create a separate java class
	 * 
	 * Rule 2 : Object Creation
	 * 
	 */

	WebDriver driver;

	public AddManufacturerPage(WebDriver driver) {
		this.driver = driver;
		PageFactory.initElements(driver, this);
	}

	@FindBy(id = "manufacturer:name")
	private WebElement nameEdt;

	@FindBy(id = "manufacturer:phone")
	private WebElement phoneEdt;

	@FindBy(id = "manufacturer:email")
	private WebElement emailEdt;

	@FindBy(id = "manufacturer:username")
	private WebElement usernameEdt;

	@FindBy(id = "manufacturer:password")
	private WebElement passwordEdt;

	@FindBy(xpath = "//input[@value = 'Add Manufacturer']")
	private WebElement addManufacturerBtn;

	@FindBy(xpath = "//input[@value = 'Log out']")
	private WebElement logoutBtn;

	public WebElement getNameEdt() {
		return nameEdt;
	}

	public WebElement getPhoneEdt() {
		return phoneEdt;
	}

	public WebElement getEmailEdt() {
		return emailEdt;
	}

	public WebElement getUsernameEdt() {
		return usernameEdt;
	}

	public WebElement getPasswordEdt() {
		return passwordEdt;
	}

	public WebElement getAddRetailerBtn() {
		return addManufacturerBtn;
	}

	public WebElement getLogoutBtn() {
		return logoutBtn;
	}
	
	public void addManufacturer(String name, String phone, String email, String username, String password)
	{
		HomePage hp = new HomePage(driver);
		hp.getAddManufacturersBtn().click();
		nameEdt.sendKeys(name);
		phoneEdt.sendKeys(phone);
		emailEdt.sendKeys(email);
		usernameEdt.sendKeys(username);
		passwordEdt.sendKeys(password);
		addManufacturerBtn.click();
	}
	

}
