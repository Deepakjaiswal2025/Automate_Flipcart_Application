package com.test.pageClasses;

import org.testng.annotations.Test;

import com.base.BaseTest;
import com.page.SearchItemsPage;

public class SearchItemsPageTest extends BaseTest {
	 SearchItemsPage search;
	 
	 @Test
	 public void verifySeachItems() throws InterruptedException {
		 search = new  SearchItemsPage(driver);
		 search.clickClosePopup();
		 
		 search.searchProducts("iphone 15");
		 
		 
		 
	 }
	

}
