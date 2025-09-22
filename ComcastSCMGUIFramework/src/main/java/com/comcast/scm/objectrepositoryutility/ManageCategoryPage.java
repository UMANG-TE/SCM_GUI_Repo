package com.comcast.scm.objectrepositoryutility;

import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import com.comcast.scm.generic.webdriverutility.WebDriverUtility;

/**
 * 
 * @author UMANG
 * 
 * This file contains manage category elements and business library to manage the 
 * category module where we can edit the existing category or we can delete the existing category
 * or we add new category.
 * 
 *  
 */
public class ManageCategoryPage extends WebDriverUtility{
	
	/*
	 * Rule 1 : Create a separate java class 
	 * 
	 * Rule 2 : Object creation
	 * 
	 */
	
	WebDriver driver;
	public ManageCategoryPage(WebDriver driver)
	{
		this.driver = driver;
		PageFactory.initElements(driver, this);
	}
	
	@FindBy(xpath = "//th[text()='Name']/../th/input[@onclick='toggle(this)']")
	private WebElement checkAllEdt;
	
	//@FindBy(xpath = "//td[text()=' CHARGERS ']/../td/input[@name = 'chkId[]']")
	//private WebElement checkboxEdt;
	
	//@FindBy(xpath = "//td[text() = '  ']/following-sibling::td/a/img[@alt='edit']")
	//private WebElement editBtn;
	
	@FindBy(xpath = "//input[@value = '+ Add Category']")
	private WebElement addNewCategoryBtn;
	
	@FindBy(xpath = "//input[@value = 'Delete']")
	private WebElement deleteCategoryBtn;


	@FindBy(xpath = "//input[@value = 'Update Category']")
	private WebElement updateCategoryBtn;
	
	@FindBy(id = "categoryName")
	private WebElement categoryNameEdt;
	
	@FindBy(id = "categoryDetails")
	private WebElement categoryDetailsEdt;
	
	@FindBy(xpath = "//input[@value = 'Add Category']")
	private WebElement addCategoryBtn;
	
	@FindBy(xpath = "//input[@value = 'Log out']")
	private WebElement logoutBtn;
	
	/* Step 3 : Object Implementation */
	
	
	public WebElement getAddCategoryBtn() {
		return addCategoryBtn;
	}

	public WebElement getLogoutBtn() {
		return logoutBtn;
	}

	public WebElement getCheckAllEdt() {
		return checkAllEdt;
	}

	public WebElement getAddNewCategoryBtn() {
		return addNewCategoryBtn;
	}

	public WebElement getDeleteCategoryBtn() {
		return deleteCategoryBtn;
	}

	public WebElement getUpdateCategoryBtn() {
		return updateCategoryBtn;
	}

	public WebElement getCategoryNameEdt() {
		return categoryNameEdt;
	}

	public WebElement getCategoryDetailsEdt() {
		return categoryDetailsEdt;
	}
	
	
	/**
	 * This method is used to add a new Category with 
	 * the following paramenters
	 * 
	 * @param categoryName
	 * @param categoryDetails
	 * @throws InterruptedException 
	 * 
	 * 
	 */
	public void addNewCategory(String categoryName, String categoryDetails) throws InterruptedException
	{
		HomePage hp = new HomePage(driver);
		hp.navigateToManageCategoryPage();
		
		JavascriptExecutor jse = (JavascriptExecutor)driver;
		jse.executeScript("arguments[0].click()", addNewCategoryBtn);
		
		//waitForElementPresent(driver, addNewCategoryBtn);
		//Thread.sleep(2000);
		//addNewCategoryBtn.click();
		
		categoryNameEdt.sendKeys(categoryName);
		categoryDetailsEdt.sendKeys(categoryDetails);
		addCategoryBtn.click();
	}
	
	
	/**
	 * This method is used to edit or delete the Existing
	 * category. 
	 * 
	 */
	public void editOrDeleteExistingCategory()
	{
		HomePage hp = new HomePage(driver);
		hp.navigateToManageCategoryPage();
	}
	
}
