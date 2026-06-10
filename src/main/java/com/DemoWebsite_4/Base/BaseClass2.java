package com.DemoWebsite_4.Base;

import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.time.Duration;
import java.util.Properties;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.locks.LockSupport;

import org.apache.commons.collections4.Get;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.AfterSuite;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeSuite;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;

public class BaseClass2 {

	protected static WebDriver driver;
	protected static Properties pro;
	
	Logger logger = LogManager.getLogger(this.getClass());
	ExtentReports extent;
	ExtentTest  test;
	@BeforeSuite
	public void loadConfig() throws IOException {
	     pro = new Properties();
		FileInputStream fil  = new FileInputStream("src/main/resources/config.properties");
		pro.load(fil);
		
		ExtentSparkReporter spark = new ExtentSparkReporter("src/test/resources/ExtentReports/extentreports.html");
		extent = new ExtentReports();
		extent.attachReporter(spark);
	}
	@BeforeMethod
	public void Setup() {
		System.out.println("Setting up webdriver:-"+this.getClass().getSimpleName());
		lunchBrowser();
		configBrowser();
		staticWait(3);
	}
	private void lunchBrowser() {
		String browser = pro.getProperty("browser");
		if(browser.equalsIgnoreCase("chrome")) {
			driver = new ChromeDriver();
		}
		else if(browser.equalsIgnoreCase("firefox")) {
			driver = new FirefoxDriver();
		}
		else if(browser.equalsIgnoreCase("edge")) {
			driver = new EdgeDriver();
		}
		else {
			throw new IllegalArgumentException("browser is not supported");
		}
	}
	private void configBrowser() {
		int implicitWait = Integer.parseInt(pro.getProperty("implicitWait"));
		test =extent.createTest("Test162");
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(implicitWait));
		driver.manage().window().maximize();
		logger.info("max the browser");
		test.info("max the browser");
		try {
			driver.get(pro.getProperty("url"));
		} catch (Exception e) {
			// TODO: handle exception
			System.out.println("browser is opened:-"+e.getMessage());
		}
		
	}
//	@AfterMethod
//	public void tearDown() {
//		if(driver!=null) {
//			driver.quit();
//		}
//	}
	@AfterSuite
	public void comp_report() {
		extent.flush();
	}
	public static  Properties getpro() {
		return pro;
	}
	
	public WebDriver getDriver() {
		return driver;
	}
	
	public void setDriver(WebDriver driver) {
		this.driver =driver;
		
	}
	public void staticWait (int seconds) {
		LockSupport.parkNanos(TimeUnit.SECONDS.toNanos(seconds));
		
	}
	
}
