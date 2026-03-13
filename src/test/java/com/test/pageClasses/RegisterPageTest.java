package com.test.pageClasses;

import org.testng.annotations.Test;

import com.base.BaseTest;
import com.page.RegisterPage;
import com.utilities.ConfigureReader;
import com.utilities.DatabaseUtils;

public class RegisterPageTest extends BaseTest {
	   
	RegisterPage register;   
	
	   @Test
    public void verifyRegisterWithOTP() throws Exception {

       register = new RegisterPage(driver);

        String mobile = ConfigureReader.getProperty("mobile");
        Thread.sleep(2000);
        register.clickClosePopup();

        register.clickLogin();

        Thread.sleep(2000);

        register.enterMobile(mobile);

        register.clikcRequestOtpBtn();

        Thread.sleep(5000);

        String otp = DatabaseUtils.fetchOTP(
        		ConfigureReader.getProperty("db_url"),
        		ConfigureReader.getProperty("db_user"),
        		ConfigureReader.getProperty("db_password"),
                mobile);

        System.out.println("Fetched OTP: " + otp);

        register.enterOtp(otp);
        log.info("OTP entered successfully");
    }

}
