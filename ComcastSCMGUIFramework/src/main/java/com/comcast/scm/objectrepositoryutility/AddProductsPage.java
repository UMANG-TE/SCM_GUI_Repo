package com.comcast.scm.objectrepositoryutility;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import com.comcast.scm.generic.webdriverutility.WebDriverUtility;

/**
 * @author UMANG
 * 
 *         This class contains Add Products page elements and the business
 *         library to add the products.
 * 
 */

public class AddProductsPage extends WebDriverUtility {

	/*
	 * Rule 1 : Create a separate java class
	 * 
	 * Rule 2 : Object Creation
	 */
	
	WebDriver driver;

	public AddProductsPage(WebDriver driver) {
		this.driver = driver;
		PageFactory.initElements(driver, this);
	}

	@FindBy(id = "product:name")
	private WebElement productNameEdt;

	@FindBy(id = "product:price")
	private WebElement priceEdt;

	@FindBy(id = "product:unit")
	private WebElement unitTypeDD;

	@FindBy(id = "product:category")
	private WebElement categoryDD;

	@FindBy(xpath = "//input[@value = '1']")
	private WebElement stockMgmtEnableBtn;

	@FindBy(linkText = "//input[@value = '2']")
	private WebElement stockMgmtDisableBtn;

	@FindBy(id = "product:description")
	private WebElement descriptionEdt;

	@FindBy(xpath = "//input[@value = 'Add Product']")
	private WebElement addProductBtn;

	@FindBy(xpath = "//input[@value = 'Log out']")
	private WebElement logoutBtn;

	public WebElement getProductNameEdt() {
		return productNameEdt;
	}

	public WebElement getPriceEdt() {
		return priceEdt;
	}

	public WebElement getUnitTypeDD() {
		return unitTypeDD;
	}

	public WebElement getCategoryDD() {
		return categoryDD;
	}

	public WebElement getStockMgmtEnableBtn() {
		return stockMgmtEnableBtn;
	}

	public WebElement getStockMgmtDisableBtn() {
		return stockMgmtDisableBtn;
	}

	public WebElement getDescriptionEdt() {
		return descriptionEdt;
	}

	public WebElement getAddProductBtn() {
		return addProductBtn;
	}

	public WebElement getLogoutBtn() {
		return logoutBtn;
	}
	
	

	public void addProduct(String productName, String price, String unitType, String category, String stockManagement, String description) throws InterruptedException {
		
		HomePage hp = new HomePage(driver);
		hp.getAddProductsBtn().click();
		productNameEdt.sendKeys(productName);
		priceEdt.sendKeys(price);
		select(unitTypeDD, unitType);
		select(categoryDD, category);
		if (stockManagement.contains("Enable")) {
			stockMgmtEnableBtn.click();
		} else {
			stockMgmtDisableBtn.click();
		}
		descriptionEdt.sendKeys(description);
		addProductBtn.click();

	}

}
