package com.comcast.scm.objectrepositoryutility;


import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.Select;

import com.comcast.scm.generic.webdriverutility.WebDriverUtility;

/**
 * @author UMANG
 * 
 *         This class contains the Add Retailers page elements and business
 *         library to add a new Retailer
 * 
 */
public class AddRetailersPage extends WebDriverUtility {

	/*
	 * Rule 1 : Create a separate java class
	 * 
	 * Rule 2 : Object Creation
	 * 
	 */
	WebDriver driver;

	public AddRetailersPage(WebDriver driver) {
		this.driver = driver;
		PageFactory.initElements(driver, this);
	}

	@FindBy(id = "retailer:username")
	private WebElement usernameEdt;

	@FindBy(id = "retailer:password")
	private WebElement passwordEdt;

	@FindBy(id = "retailer:areaCode")
	private WebElement areaCodeDD;

	@FindBy(id = "retailer:phone")
	private WebElement phoneEdt;

	@FindBy(id = "retailer:email")
	private WebElement emailEdt;

	@FindBy(id = "retailer:address")
	private WebElement addressEdt;

	@FindBy(xpath = "//input[@value = 'Add Retailer']")
	private WebElement addRetailerBtn;

	@FindBy(xpath = "//input[@value = 'Log out']")
	private WebElement logoutBtn;

	/* Step 3 : Object implementation */
	
	public WebElement getUsernameEdt() {
		return usernameEdt;
	}

	public WebElement getPasswordEdt() {
		return passwordEdt;
	}

	public WebElement getAreaCodeEdt() {
		return areaCodeDD;
	}

	public WebElement getPhoneEdt() {
		return phoneEdt;
	}

	public WebElement getEmailEdt() {
		return emailEdt;
	}

	public WebElement getAddressEdt() {
		return addressEdt;
	}

	public WebElement getAddRetailerBtn() {
		return addRetailerBtn;
	}

	public WebElement getLogoutBtn() {
		return logoutBtn;
	}

	/***
	 * 
	 * This method is used to add a new Retailer by accepting the 
	 * following parameters.
	 * 
	 * @param username
	 * @param password
	 * @param value
	 * @param phone
	 * @param email
	 * @param address
	 * @throws InterruptedException
	 */
	
	public void addRetailer(String username, String password,String value, String phone, String email,
			String address) throws InterruptedException {
		HomePage hp = new HomePage(driver);
		hp.getAddRetailersBtn().click();
		usernameEdt.sendKeys(username);
		passwordEdt.sendKeys(password);
		areaCodeDD.click();
        //  Select sal=new Select(areaCodeDD);
        //  sal.selectByVisibleText(areaCode);
		WebElement sda=driver.findElement(By.id("retailer:areaCode"));
		Select sal=new Select(sda);
		sal.selectByValue(value);
		sda.click();
		
		phoneEdt.sendKeys(phone);
		emailEdt.sendKeys(email);
		addressEdt.sendKeys(address);
		addRetailerBtn.click();

	}

}
