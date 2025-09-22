package com.comcast.scm.objectrepositoryutility;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import com.comcast.scm.generic.webdriverutility.WebDriverUtility;

public class HomePage {
	
	/* Step 1 : Creation of Separate Java Class */
	/* Step 2 : Object Creeation */
	
	WebDriverUtility wdu = new WebDriverUtility();
	
	WebDriver driver;
	public HomePage(WebDriver driver)
	{
		this.driver = driver;
		PageFactory.initElements(driver, this);
	}
	
	
	@FindBy(linkText = "Retailers")
	private WebElement retailersBtn;
	
	@FindBy(linkText = "Manufacturers")
	private WebElement manufacturersBtn;
	
	@FindBy(linkText = "Distributors")
	private WebElement distributorsBtn;
	
	@FindBy(linkText = "Products")
	private WebElement productsBtn;
	
	@FindBy(linkText = "Orders")
	private WebElement ordersBtn;
	
	@FindBy(linkText = "Invoice")
	private WebElement invoiceBtn;
	
	@FindBy(linkText = "Add Products")
	private WebElement addProductsBtn;
	
	@FindBy(linkText = "Add Retailers")
	private WebElement addRetailersBtn;
	
	@FindBy(linkText = "Add Manufacturer")
	private WebElement addManufacturersBtn;
	
	@FindBy(linkText = "Add Distributor")
	private WebElement addDistributorBtn;
	
	@FindBy(linkText = "Manage Unit")
	private WebElement manageUnitBtn;
	
	@FindBy(linkText = "Manage Category")
	private WebElement manageCategoryBtn;
	
	@FindBy(linkText = "Manage Area")
	private WebElement manageAreaBtn;
	
	@FindBy(linkText = "Change Password")
	private WebElement changePasswordBtn;
	
	@FindBy(className = "submit_button")
	private WebElement logOutBtn;
	
	
	/* Step 4 : Object Encapsulation */
	
	
	public WebElement getRetailerBtn() {
		return retailersBtn;
	}

	public WebElement getManufacturersBtn() {
		return manufacturersBtn;
	}

	public WebElement getDistributorsBtn() {
		return distributorsBtn;
	}

	public WebElement getProductsBtn() {
		return productsBtn;
	}

	public WebElement getOrdersBtn() {
		return ordersBtn;
	}

	public WebElement getInvoiceBtn() {
		return invoiceBtn;
	}

	public WebElement getAddProductsBtn() {
		return addProductsBtn;
	}

	public WebElement getAddRetailersBtn() {
		return addRetailersBtn;
	}

	public WebElement getAddManufacturersBtn() {
		return addManufacturersBtn;
	}

	public WebElement getAddDistributorBtn() {
		return addDistributorBtn;
	}

	public WebElement getManageUnitBtn() {
		return manageUnitBtn;
	}

	public WebElement getManageCategoryBtn() {
		return manageCategoryBtn;
	}

	public WebElement getManageAreaBtn() {
		return manageAreaBtn;
	}

	public WebElement getChangePasswordBtn() {
		return changePasswordBtn;
	}

	public WebElement getLogOutBtn() {
		return logOutBtn;
	}
	
	public void navigateToRetailersPage()
	{
		wdu.moveToElement(driver, retailersBtn);
		retailersBtn.click();
	}
	
	public void navigateToManufacturersPage()
	{
		wdu.moveToElement(driver, manufacturersBtn);
		manufacturersBtn.click();
	}
	
	public void navigateToDistributorsPage()
	{
		wdu.moveToElement(driver, distributorsBtn);
		distributorsBtn.click();
	}
	
	public void navigateToProductsPage()
	{
		wdu.moveToElement(driver, productsBtn);
		productsBtn.click();
	}
	
	public void navigateToOrdersPage()
	{
		wdu.moveToElement(driver, ordersBtn);
		ordersBtn.click();
	}
	
	public void navigateToInvoicePage()
	{
		wdu.moveToElement(driver, invoiceBtn);
		invoiceBtn.click();
	}
	
	public void navigateToAddProductsPage()
	{
		wdu.moveToElement(driver, addProductsBtn);
		addProductsBtn.click();
	}
	
	public void navigateToAddRetailersPage()
	{
		wdu.moveToElement(driver, addRetailersBtn);
		addRetailersBtn.click();
	}
	
	public void navigateToAddManufacturerPage()
	{
		wdu.moveToElement(driver, addManufacturersBtn);
		addManufacturersBtn.click();
	}
	
	public void navigateToAddDistributorPage()
	{
		wdu.moveToElement(driver, addDistributorBtn);
		addDistributorBtn.click();
	}
	
	public void navigateToManageUnitPage()
	{
		wdu.moveToElement(driver, manageUnitBtn);
		manageUnitBtn.click();
	}
	
	public void navigateToManageCategoryPage()
	{
		wdu.moveToElement(driver, manageCategoryBtn);
		manageCategoryBtn.click();
	}
	
	public void navigateToManageAreaPage()
	{
		wdu.moveToElement(driver, manageAreaBtn);
		manageAreaBtn.click();
	}
	
	public void navigateToChangePasswordPage()
	{
		wdu.moveToElement(driver, changePasswordBtn);
		changePasswordBtn.click();
	}
	
	public void logout()
	{
		wdu.moveToElement(driver, logOutBtn);
		logOutBtn.click();
	}
		
}
