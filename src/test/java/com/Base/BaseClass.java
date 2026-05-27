package com.Base;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.ie.InternetExplorerDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;

import com.Pages.LandingPage;
import com.Pages.LoginPage;
import com.utilities.ReadConfig;

public class BaseClass {

	public static WebDriver driver;
	public  LandingPage lp;
	public  LoginPage login;

	@BeforeMethod
	public void setUp() throws Exception {
		String brName = ReadConfig.readConfig("browser");

		if (brName.equalsIgnoreCase("chrome")) {
			driver = new ChromeDriver();
		} else if (brName.equalsIgnoreCase("firefox")) {
			driver = new FirefoxDriver();
		} else if (brName.equalsIgnoreCase("ie")) {
			driver = new InternetExplorerDriver();
		} else {
			System.out.println("Invalid browser Name!!!");
		}
		String Url = ReadConfig.readConfig("url");
		driver.get(Url);
		driver.manage().window().maximize();
		lp= new LandingPage(driver);
		 login= new LoginPage(driver);
	}

	@AfterMethod
	public void tearDown() {
		driver.quit();
	}
}
