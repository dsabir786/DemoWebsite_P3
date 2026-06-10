package com.DemoWebsite_4_Test;

import org.openqa.selenium.WebDriver;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import com.DemoWebsite_4.Base.BaseClass2;

import Pages.LoginPageD;

public class LoginTest1  extends  BaseClass2{
	
	public LoginPageD logint;
	@BeforeMethod
	public void setup() {
		logint = new LoginPageD(getDriver());
	}
	@Test
	public void ValidLogin_TC01() {
		logint.loginp1("johnwi77@gmail.com", "Khan@007");
	}

}
