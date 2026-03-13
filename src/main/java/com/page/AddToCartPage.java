package com.page;

import java.util.List;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class AddToCartPage extends BasePage {

	public AddToCartPage(WebDriver driver) {
		super(driver);
	}
	
//	@FindBy(xpath="//div[normalize-space()='Apple iPhone 15 (Black, 128 GB)']")
//	WebElement firstproduct;

//	@FindBy(xpath="//button[normalize-space()='Add to cart']")  // It's not work because in flipcart there is no any button are available with the text of Add to Cart
//	WebElement addToCartBtn;
//	
	
//	public void clickFirstProduct() {
//		isToBeClickable(firstproduct);
//	}
	
	@FindBy(xpath="//div[@class='RG5Slk']")
	List<WebElement> productTitles;
	
	@FindBy(xpath="//div[@class='hZ3P6w DeU9vF']")
	List<WebElement> productPrices;
	
	@FindBy(xpath="//*[name()='g' and contains(@clip-path,'url(#AddTo')]")
	WebElement addToCartBtn;
	
	 @FindBy(xpath="//a[@class='T2CNXf QqLTQ-']")
	 WebElement cartItem;
	 
	 @FindBy(xpath = "//img[@alt='Cart']")
	 WebElement iconOfAddToCartBtn;

	 @FindBy(xpath="//div[contains(text(),'Remove')]")
	 WebElement removeBtn;
	
	public void selectProductByFilters(String storage, String color, int maxPrice) {
		System.out.println("Total size of products price :"+ productPrices.size());
		System.out.println("Total size of products :"+ productTitles.size());
		
		for(int i=0; i<productTitles.size(); i++) {
			
			String name = productTitles.get(i).getText();
			
			String priceText = productPrices.get(i).getText();
			
			int price = Integer.parseInt(priceText.replace("₹", "").replace(",", ""));
			

            if(name.contains(storage) && name.contains(color) && price < maxPrice) {

                productTitles.get(i).click();
                break;
            }
			
		}
		
	}
	
	
	
	public void clickAddtoCart() {
		isToBeClickable(addToCartBtn);
	}
	
	public void clickIconOfAddToCartBtn() {
		isToBeClickable(iconOfAddToCartBtn);
	}
	  public String getCartItem(){

	        return cartItem.getText();
	    }
	  public void removeProduct(){

	       isToBeClickable(removeBtn);
	    }
	
	

}
