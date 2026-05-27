package com.Pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.PageFactory;

public class InitializeWebElement {

	InitializeWebElement(WebDriver driver)
	{
		PageFactory.initElements(driver,this);
	}
	
}
