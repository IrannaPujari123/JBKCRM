package com.TestCases;

import org.testng.Assert;
import org.testng.annotations.Test;

import com.Base.BaseClass;

public class LandingPageTestCase extends BaseClass{

	@Test
	 void testLoginLink()
	{
		lp.login();
		Assert.assertTrue(driver.getCurrentUrl().contains("login"));
	}
	@Test
	void testRegisterLink()
	{
		lp.register();
		Assert.assertTrue(driver.getCurrentUrl().contains("register"));
	}
	@Test
	void testInvalidSearchTextbox()
	{
		lp.searchStore("jgdgdqw");
		lp.search();
		Assert.assertEquals(lp.noProduct(), "No products found.");
		
	}
	@Test
	void testAvdanceSearchLink()
	{
		lp.advanceSearch();
		Assert.assertTrue(driver.getCurrentUrl().contains("search"));
	}
}
