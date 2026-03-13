package com.base;


import java.time.Duration;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.openqa.selenium.WebDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import com.utilities.ConfigureReader;
import com.utilities.DriverFactory;

public class BaseTest {
	
	protected WebDriver driver;
	protected Logger log = LogManager.getLogger(BaseTest.class);
	
	@BeforeMethod
	public void setup() {
		
		ConfigureReader.loadConfig();
		log.info("Setting Browser setup...");
		driver = DriverFactory.initDriver(ConfigureReader.getProperty("browser"));
		log.info("Browser launched successfully...");
		
		driver.get(ConfigureReader.getProperty("url"));
		log.info("Application oppend Successfully....");
		
		driver.manage().window().maximize();
		int wait = Integer.parseInt(ConfigureReader.getProperty("implicitWait"));
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(wait));
		
		   
		   
	}
	
	@AfterMethod
	public void tearDown() {
		log.info("closing browser...");
	   if(driver!=null) {
//		   driver.quit();
//		   driver = null;	   
	   }
	}
	

}
