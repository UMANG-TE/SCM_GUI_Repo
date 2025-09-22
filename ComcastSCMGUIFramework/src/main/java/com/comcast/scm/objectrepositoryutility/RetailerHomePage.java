package com.comcast.scm.objectrepositoryutility;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import com.comcast.scm.generic.webdriverutility.WebDriverUtility;

/**
 * @author UMANG
 * 
 * This class contains Home page elements of Retailer and various methos to navigate to respective WebElement pages. 
 */

public class RetailerHomePage {
	
	/*
	 * Step 1 : Create a Separate java class
	 * 
	 * Step 2 : Object Creation 
	 * 
	 */
	WebDriverUtility wdu = new WebDriverUtility();
	
	WebDriver driver;
	public RetailerHomePage(WebDriver driver)
	{
		this.driver = driver;
		PageFactory.initElements(driver, this);
	}
	
	
	@FindBy(linkText = "New Order")
	private WebElement newOrderBtn;
	
	@FindBy(linkText = "Edit Profile")
	private WebElement editProfileBtn;
	
	@FindBy(linkText = "Products")
	private WebElement productsPageBtn;
	
	@FindBy(linkText = "My Orders")
	private WebElement myOrdersPageBtn;
	
	@FindBy(linkText = "My Invoices")
	private WebElement myInvoicesPageBtn;
	
	@FindBy(className = "submit_button")
	private WebElement logOutBtn;
	
	
	// Rule 3 : Object Encasulation
	
	public WebElement getNewOrderBtn() {
		return newOrderBtn;
	}

	public WebElement getEditProfileBtn() {
		return editProfileBtn;
	}

	public WebElement getProductsPageBtn() {
		return productsPageBtn;
	}

	public WebElement getMyOrdersPageBtn() {
		return myOrdersPageBtn;
	}

	public WebElement getMyInvoicesPageBtn() {
		return myInvoicesPageBtn;
	}

	public WebElement getLogOutBtn() {
		return logOutBtn;
	}
	
	public void navigateToPlaceNewOrder()
	{
		wdu.moveToElement(driver, newOrderBtn);
		newOrderBtn.click();
	}
	
	public void navigateToEditProfile()
	{
		wdu.moveToElement(driver, editProfileBtn);
		editProfileBtn.click();
	}
	
	public void navigateToProductsPage()
	{
		wdu.moveToElement(driver, productsPageBtn);
		productsPageBtn.click();
	}
	
	public void navigateToMyOrdersPage()
	{
		wdu.moveToElement(driver, myOrdersPageBtn);
		myOrdersPageBtn.click();
	}
	
	public void navigateToMyInvoicesPage()
	{
		wdu.moveToElement(driver, myInvoicesPageBtn);
		myInvoicesPageBtn.click();
	}
	
}
