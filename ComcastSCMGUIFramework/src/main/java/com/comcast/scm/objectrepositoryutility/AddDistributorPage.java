package com.comcast.scm.objectrepositoryutility;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import com.comcast.scm.generic.webdriverutility.WebDriverUtility;

/**
 * @author UMANG
 * 
 *         This class contains the Add Distributor
 *         page elements and business
 *         library to add a new Distributor
 * 
 */

public class AddDistributorPage extends WebDriverUtility {

	/*
	 * Rule 1 : Create a separate java class
	 * 
	 * Rule 2 : Object Creation
	 * 
	 */

	WebDriver driver;

	public AddDistributorPage(WebDriver driver) {
		this.driver = driver;
		PageFactory.initElements(driver, this);
	}

	@FindBy(id = "distributor:name")
	private WebElement nameEdt;

	@FindBy(id = "distributor:email")
	private WebElement emailEdt;
	
	@FindBy(id = "distributor:phone")
	private WebElement phoneEdt;
	
	@FindBy(id = "distributor:address")
	private WebElement addressEdt;

	@FindBy(xpath = "//input[@value = 'Add Distributor']")
	private WebElement addDistributorBtn;

	@FindBy(xpath = "//input[@value = 'Log out']")
	private WebElement logoutBtn;

	/* Step 3: Object Encapsulation */ 
	
	public WebElement getNameEdt() {
		return nameEdt;
	}
	
	public WebElement getEmailEdt() {
		return emailEdt;
	}

	public WebElement getPhoneEdt() {
		return phoneEdt;
	}

	public WebElement getAddressEdt() {
		return addressEdt;
	}

	public WebElement getAddDistributorBtn() {
		return addDistributorBtn;
	}

	public WebElement getLogoutBtn() {
		return logoutBtn;
	}
	
	/**
	 * This method is used to add a new Distributor using the following parameters as input to 
	 * the addDistributor function.
	 * 
	 * @param name
	 * @param email
	 * @param phone
	 * @param address
	 * @throws InterruptedException
	 */

	public void addDistributor(String name,String email, String phone, String address) throws InterruptedException {
		HomePage hp = new HomePage(driver);
		hp.getAddDistributorBtn().click();
		nameEdt.sendKeys(name);
		Thread.sleep(2000);;
		emailEdt.sendKeys(email);
		Thread.sleep(1000);
		phoneEdt.sendKeys(phone);
		addressEdt.sendKeys(address);
		addDistributorBtn.click();
	}

}
