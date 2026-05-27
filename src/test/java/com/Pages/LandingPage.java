package com.Pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class LandingPage extends InitializeWebElement{

	@FindBy(linkText ="Login") WebElement linkLogin;
	@FindBy(linkText ="Register") WebElement linkRegister;
	@FindBy(name ="search[keywords]")  WebElement txtSearch;
	@FindBy(xpath ="//button[@value='Search']") WebElement btnSearch;
	@FindBy(linkText ="Advanced Search")  WebElement linkAdvanceSearch;
	@FindBy(xpath ="//li[text()='No products found.']")  WebElement noProductFound;
	
	public LandingPage(WebDriver driver)
	{
		super(driver);
	}
	
	public  void login()
	{
		linkLogin.click();
	}
	public  void register()
	{
		linkRegister.click();
	}
	public  void searchStore(String value)
	{
		txtSearch.sendKeys(value);;
	}
	public  void search()
	{
		btnSearch.click();
	}
	public  void advanceSearch()
	{
		linkAdvanceSearch.click();
	}
	public  String noProduct()
	{
		return noProductFound.getText();
	}
}
