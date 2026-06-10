package Pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

import ActionDriver.ActionDriver;

public class LoginPageD {

	private ActionDriver actionDriver;
	
	private By emid = By.id("Email");
	private By pswd= By.id("Password");
	private By logbt =By.xpath("(//input[@type=\"submit\"])[2]");
	
	public LoginPageD(WebDriver driver) {
		this.actionDriver = new ActionDriver(driver);
	}
	
	public void loginp1(String emiid,String password) {
		actionDriver.enterText(emid, emiid);
		actionDriver.enterText(pswd, password);
		actionDriver.Click(logbt);
	}
	
}
