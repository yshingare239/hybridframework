package com.Utilitie;

import org.openqa.selenium.WebElement;

public class Library {
	
	public static void custom_sendkey(WebElement element, String value) {
		try {
			element.sendKeys(value);
		}catch(Exception e) {
			System.out.println(e.getMessage());
			
		}
		
	}
	public static void custom_loginbtn(WebElement element) {
		try {
			element.click();
		}catch(Exception e) {
			System.out.println(e.getMessage());
		}
	}

}
