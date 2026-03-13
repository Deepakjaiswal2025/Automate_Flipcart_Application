package com.page;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class BasePage {
	protected static WebDriver driver;
	WebDriverWait wait;
	
	// constructor
   public BasePage(WebDriver driver) {
	   this.driver = driver;
	   PageFactory.initElements(driver, this);
	   
	   wait = new WebDriverWait(driver, Duration.ofSeconds(10));
   }
	
    // some ruseable method
   
   public void isToBeClickable(WebElement element) {
	   wait.until(ExpectedConditions.elementToBeClickable(element));
	   element.click();
   }
	
   public boolean isVisible(WebElement element) {
	   wait.until(ExpectedConditions.invisibilityOf(element));
	   return element.isDisplayed();
   }
   
   public void isSendKeys(WebElement element, String text) {
	   wait.until(ExpectedConditions.elementToBeClickable(element));
	   element.click();
	   element.sendKeys(text);
   }

}
