package com.Pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class LoginPage extends InitializeWebElement  {

	@FindBy(name = "username") WebElement txtEmailAddress;
	@FindBy(name = "password") WebElement txtPassword;
	@FindBy(name = "remember") WebElement checkRemember;
	@FindBy(xpath = "//button[@name='submit']") WebElement btnLogin;
	@FindBy(xpath = "//small[text()='Please enter a valid email address.']") WebElement emailErrorText;
	
	public LoginPage(WebDriver driver)
	{
		super(driver);
	}
	
	
	public void emailAddress(String email)
	{
		txtEmailAddress.sendKeys(email);
	}
	public void password(String pass)
	{
		txtPassword.sendKeys(pass);
	}
	public void remember()
	{
		checkRemember.click();
	}
	public void login()
	{
		btnLogin.click();
	}
	public String emailError()
	{
		return emailErrorText.getText();
	}
}
