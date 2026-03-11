package com.Test;

import org.openqa.selenium.support.PageFactory;
import org.testng.annotations.Test;

import com.PageObject.Loginpom;
import com.Utilitie.BaseClass;
import com.Utilitie.Library;

public class Test_TC_001 extends BaseClass{
	
	@Test
	public void verify_login_page() {
		Loginpom login=PageFactory.initElements(driver, Loginpom.class);
		Library.custom_sendkey(login.getTxt_email(), "test@1234");
		Library.custom_sendkey(login.getTxt_password(), "1234567");
	    Library.custom_loginbtn(login.getBtn_login());
	   
		
	}

}
