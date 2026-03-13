package com.test.pageClasses;

import java.util.Set;

import org.testng.Assert;
import org.testng.annotations.Test;

import com.base.BaseTest;
import com.page.AddToCartPage;
import com.page.SearchItemsPage;

public class AddToCartPageTest extends BaseTest {
	
	AddToCartPage addTocart;
	SearchItemsPage search;
	
	@Test(priority = 1)
	public void verifyItemsAddToCart() throws InterruptedException {
		search = new SearchItemsPage(driver);
		addTocart = new AddToCartPage(driver);	
		
		search.clickClosePopup();
		search.searchProducts("iphone 15");
		
		
		
		// we will need to window handle beacuse after clicking firstproduct new window is open but driver stil control on parent window
		// that's why neet tonhandles window By using driver.switchTo.window();
		
		String parentWindow = driver.getWindowHandle();
		
		//addTocart.clickFirstProduct();
		
		addTocart.selectProductByFilters("128 GB", "Black", 60000);
		log.info("All conditions matched...");
		
		// After click first product another tab is open that's mean to window we handles thses by using driver.getWindowHandles() . in Set<>
		  Set<String> windows =  driver.getWindowHandles();
		  
		  System.out.println("Total size of window: "+ windows.size());
		  for(String window : windows) {
			 if(!window.equals(parentWindow)) {
				 driver.switchTo().window(window);
				 break;
			 }
			 
		  }
		  
		
		
		addTocart.clickAddtoCart();
		log.info("Item addToCart successfully..");
		Thread.sleep(2000);
		
		String item = addTocart.getCartItem();
		Assert.assertTrue(item.contains("iphone"));
		log.info("Item is stored in addTocart..");
		
		addTocart.removeProduct();
		log.info("Remove item form addTocart..");
		
	}
	/*
	@Test(priority= 2)
	public void verifyItemToCard() {
		String item = addTocart.getCartItem();
		Assert.assertTrue(item.contains("iphone"));
		log.info("Item is stored in addTocart..");
		
	}
	
	@Test(priority= 3)
	public void verifyRemoveItemToCard() {
		addTocart.removeProduct();
		log.info("Remove item form addTocart..");
	}
	
*/
}