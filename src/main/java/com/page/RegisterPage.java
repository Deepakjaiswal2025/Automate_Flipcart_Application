package com.page;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class RegisterPage extends BasePage {
	
	public RegisterPage(WebDriver driver) {
		super(driver);
	}
	
	@FindBy(xpath="//span[@class='b3wTlE']")
	WebElement closePopup;
	
	@FindBy(xpath="//a[text()='Login']")
	WebElement clickLoginLink;
	
	@FindBy(xpath="//input[contains(@class,'c3Bd2c')]")
	WebElement mobileField;
	
	@FindBy(xpath = "//button[text() = 'Request OTP']")
	WebElement requestOtpBtn;
	
	@FindBy(xpath = "//input[@type='text']")
	WebElement otpField;
	
	public void clickClosePopup() {
		isToBeClickable(closePopup);
	}
	
	public void clickLogin() {
		isToBeClickable(clickLoginLink);
	}
	
	 public void enterMobile(String mobile) {
		 isSendKeys(mobileField, mobile);
	 }
	 
	 public void clikcRequestOtpBtn() {
			isToBeClickable(requestOtpBtn);
	 }
	 public void enterOtp(String otp) {
		 isSendKeys(otpField, otp);
	 }
    
}
