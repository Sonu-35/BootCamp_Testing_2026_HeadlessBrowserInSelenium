package com.selenium.headlessBrowser;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

import library.Reusability;

public class HeadlessBrowserDemo {
	
	public static void main(String[] args) throws Exception{
		System.setProperty("webdriver.chrome.driver", "./ChromeDriver/ChromeSetup.exe");
		ChromeOptions options = new ChromeOptions();
		options.addArguments("headless");
		options.addArguments("window-size-1366x768");
		WebDriver driver = new ChromeDriver(options);
		driver.get("https://www.login.hiox.com/login?referrer=easycalculation.com");
		Reusability.capturedScreenShot(driver, "1. Launch Application");
		System.out.println("Browser Tilte is: " + driver.getTitle());
		
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		
		driver.findElement(By.id("log-email")).sendKeys("198237901");
		Reusability.capturedScreenShot(driver, "2. Enter UserName");
		
		driver.findElement(By.id("password")).sendKeys("hello@123");
		Reusability.capturedScreenShot(driver, "3. Enter password");
		driver.manage().timeouts().pageLoadTimeout(Duration.ofSeconds(20));
		
		driver.findElement(By.xpath("//input[@name= 'log_submit']")).click();
		Reusability.capturedScreenShot(driver, "4. Click Submit Applications");
	}
}
