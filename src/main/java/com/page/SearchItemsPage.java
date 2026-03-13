package com.page;

import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class SearchItemsPage extends BasePage {

	public SearchItemsPage(WebDriver driver) {
		super(driver);
		
	}
	
	@FindBy(xpath="//span[@class='b3wTlE']")
	WebElement closePopup;
	
	@FindBy(name="q")
	WebElement searchBar;
	

	public void clickClosePopup() {
		isToBeClickable(closePopup);
	}
	
	public void searchProducts(String product) {
		searchBar.click();
		searchBar.sendKeys(product);
		searchBar.sendKeys(Keys.ENTER);
	}

	

}
