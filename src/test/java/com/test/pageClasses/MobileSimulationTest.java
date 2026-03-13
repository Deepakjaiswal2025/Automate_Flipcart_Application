package com.test.pageClasses;

import java.util.HashMap;
import java.util.Map;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

public class MobileSimulationTest {

    public static void main(String[] args) throws InterruptedException {

        // Step 1: Create mobile device configuration
        Map<String, String> mobileEmulation = new HashMap<>();
        mobileEmulation.put("deviceName", "iPhone X");

        // Step 2: Create ChromeOptions
        ChromeOptions options = new ChromeOptions();
        options.setExperimentalOption("mobileEmulation", mobileEmulation);

        // Step 3: Launch browser with mobile view
        WebDriver driver = new ChromeDriver(options);

        driver.manage().window().maximize();

        // Step 4: Open website
        driver.get("https://www.flipkart.com");

        Thread.sleep(3000);

        // Step 5: Close login popup
   //     driver.findElement(By.xpath("//span[@class='b3wTlE']")).click();

        // Step 6: Search product
        driver.findElement(By.name("q")).sendKeys("iphone 15");

        driver.findElement(By.name("q")).submit();

        Thread.sleep(4000);

        System.out.println("Mobile simulation working successfully");

        driver.quit();
    }
}