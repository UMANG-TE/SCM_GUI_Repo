package com.comcast.scm.objectrepositoryutility;

import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import com.comcast.scm.generic.webdriverutility.WebDriverUtility;

/**
 * @author UMANG
 * 
 * This class contains New Order page elements and business business library like palcing new Order.
 * 
 * 
 */

public class NewOrderByRetailerPage extends WebDriverUtility {
	
	/*
	 * Rule 1 : Create a separate java class
	 * 
	 * Rule 2 : Object Creation
	 * 
	 */

	WebDriver driver;

	public NewOrderByRetailerPage(WebDriver driver) {
		this.driver = driver;
		PageFactory.initElements(driver, this);
	}
	
	
	@FindBy(id = "1")
	private WebElement butterPuff;
	
	@FindBy(id = "2")
	private WebElement cornPuff;
	
	@FindBy(id = "3")
	private WebElement garlicCheeseRoll;
	
	@FindBy(id = "4")
	private WebElement butterStuffedBun;
	
	@FindBy(id = "5")
	private WebElement paneerTikkaSBun;
	
	@FindBy(id = "6")
	private WebElement burgerBun4PCS;
	
	@FindBy(id = "7")
	private WebElement hotDogBun4PCS;
	
	@FindBy(id = "8")
	private WebElement garlicLauf;
	
	@FindBy(id = "9")
	private WebElement dabeliBun12PCS;
	
	@FindBy(id = "10")
	private WebElement pizzaBase4PCS;
	
	@FindBy(id = "11")
	private WebElement PizzaSauce;
	
	@FindBy(id = "12")
	private WebElement sweetOnionSauce;
	
	@FindBy(id = "13")
	private WebElement strawberryCake1KG;
	
	@FindBy(id = "14")
	private WebElement chocoChipsCake1KG;
	
	@FindBy(id = "15")
	private WebElement belgiumCake1KG;
	
	@FindBy(id = "17")
	private WebElement geloooyum;
	
	@FindBy(id = "18")
	private WebElement sTEEL_CHAIR;
	
	@FindBy(id = "19")
	private WebElement pLASTIC_TABLE;
	
	@FindBy(id = "20")
	private WebElement wOODEN_BED;
	
	@FindBy(id = "21")
	private WebElement woODEN_CHAIR;
	
	@FindBy(id = "22")
	private WebElement wOODEN_CHAIR;
	
	@FindBy(id = "btnSubmit")
	private WebElement postOrderBtn;
	
	@FindBy(xpath = "//input[@value = 'Log out']")
	private WebElement logoutBtn;

	public WebElement getPostOrderBtn() {
		return postOrderBtn;
	}

	public WebElement getLogoutBtn() {
		return logoutBtn;
	}

	public WebElement getButterPuff() {
		return butterPuff;
	}

	public WebElement getCornPuff() {
		return cornPuff;
	}

	public WebElement getGarlicCheeseRoll() {
		return garlicCheeseRoll;
	}

	public WebElement getButterStuffedBun() {
		return butterStuffedBun;
	}

	public WebElement getPaneerTikkaSBun() {
		return paneerTikkaSBun;
	}

	public WebElement getBurgerBun4PCS() {
		return burgerBun4PCS;
	}

	public WebElement getHotDogBun4PCS() {
		return hotDogBun4PCS;
	}

	public WebElement getGarlicLauf() {
		return garlicLauf;
	}

	public WebElement getDabeliBun12PCS() {
		return dabeliBun12PCS;
	}

	public WebElement getPizzaBase4PCS() {
		return pizzaBase4PCS;
	}

	public WebElement getPizzaSauce() {
		return PizzaSauce;
	}

	public WebElement getSweetOnionSauce() {
		return sweetOnionSauce;
	}

	public WebElement getStrawberryCake1KG() {
		return strawberryCake1KG;
	}

	public WebElement getChocoChipsCake1KG() {
		return chocoChipsCake1KG;
	}

	public WebElement getBelgiumCake1KG() {
		return belgiumCake1KG;
	}

	public WebElement getGeloooyum() {
		return geloooyum;
	}

	public WebElement getsTEEL_CHAIR() {
		return sTEEL_CHAIR;
	}

	public WebElement getpLASTIC_TABLE() {
		return pLASTIC_TABLE;
	}

	public WebElement getwOODEN_BED() {
		return wOODEN_BED;
	}

	public WebElement getWoODEN_CHAIR() {
		return woODEN_CHAIR;
	}

	public WebElement getwOODEN_CHAIR() {
		return wOODEN_CHAIR;
	}
	
	
	public void addNewOrder(String qty1, String qty2, String qty3) throws InterruptedException
	{
		RetailerHomePage rhp = new RetailerHomePage(driver);
		rhp.navigateToPlaceNewOrder();
		sTEEL_CHAIR.sendKeys(qty1);
		pLASTIC_TABLE.sendKeys(qty2);
		wOODEN_BED.sendKeys(qty3);
		JavascriptExecutor jse = (JavascriptExecutor)driver;
		jse.executeScript("arguments[0].click()", postOrderBtn);
		
		logoutBtn.click();
		
		driver.quit();
		
		
	}
	
	
}
