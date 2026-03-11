package com.Utilitie;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;



public class BaseClass {
	public static WebDriver driver;
	
	@BeforeMethod
	public void Browse_lounch() throws Exception{
		
		 driver =new ChromeDriver();
		driver.get("https://www.facebook.com/login/");
		
		Thread.sleep(3000);
		driver.manage().window().maximize();
		
	}

	@AfterMethod
	public void Browser_Close() {
		driver.close();
	}

}
