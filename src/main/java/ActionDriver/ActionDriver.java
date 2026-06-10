package ActionDriver;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import com.DemoWebsite_4.Base.BaseClass2;

public class ActionDriver {

	private WebDriver driver;
	private WebDriverWait wait;
	
	public ActionDriver(WebDriver driver) {
		this.driver = driver;
		int explicitWait =Integer.parseInt(BaseClass2.getpro().getProperty("explicitWait"));
		this.wait = new WebDriverWait(driver, Duration.ofSeconds(explicitWait));
	}
	
	public void Click(By by) {
		waitforToBeClickable(by);
		driver.findElement(by).click();
	}
	
	public void enterText(By by,String value) {
		waitforToBeVisible(by);
		driver.findElement(by).clear();
		driver.findElement(by).sendKeys(value);
	}
	
	public void getText(By by) {
		waitforToBeVisible(by);
		driver.findElement(by).getText();
	}
	
	public void CompareText(By by,String expectedText) {
		waitforToBeVisible(by);
		String actualText = driver.findElement(by).getText();
		if(expectedText.equals(actualText)) {
			System.out.println("Texts are matching"+actualText+"are equals"+expectedText);
		}
		else {
			System.out.println("Texts are not matching"+actualText+"are equals"+expectedText);
		}
	}
	
	public boolean isDisplayed(By by) {
		waitforToBeVisible(by);
		boolean isDisplayed = driver.findElement(by).isDisplayed();
		if(isDisplayed) {
			System.out.println("element is visible");
			return isDisplayed;
		}
		else {
			return false;
		}
	}
	
	public void scrollToElement(By by) {
		waitforToBeVisible(by);
		JavascriptExecutor js = (JavascriptExecutor)driver;
		WebElement element =driver.findElement(by);
		js.executeScript("arguments[0], scorllIntoView(true)",element);
	}
	
	public void waitforLoadPage(int timeOutInSec) {
	wait.withTimeout(Duration.ofSeconds(timeOutInSec)).until(WebDriver->((JavascriptExecutor)WebDriver)
			.executeScript("return documents.readystate").equals("complete"));
	}
	private void waitforToBeClickable(By by) {
		wait.until(ExpectedConditions.elementToBeClickable(by));
		
	}
	
	private void waitforToBeVisible(By by) {
		wait.until(ExpectedConditions.visibilityOfElementLocated(by));
		
	}
}
