package com.TestCases;

import org.testng.Assert;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import com.Base.BaseClass;

public class LoginPageTestCases extends BaseClass {

	@Test(dataProvider = "LoginTestData")
	void testLoginPage(String email, String password, String isValid)
	{
		lp.login();
		login.emailAddress(email);
		login.password(password);
		login.remember();
		login.login();
		if(isValid.equals("1"))
		{
			Assert.assertEquals(driver.getCurrentUrl(), "https://javabykiran.in/other/CC/index.php?_a=account");
		}else if(isValid.equals("2"))
		{
		   Assert.assertEquals(login.emailError(),"Please enter a valid email address.");
		}
		
	}

	@DataProvider(name = "LoginTestData",indices = 0)
	public String[][] testData() {
		String data[][] = { { "iranna@gmail.com", "Iranna@123", "1" }, { "uqwhdqwh", "126e12yehd", "2" },
				{ " ", " ", "2" }, { "@#$%^", "#$%^&", "2" }

		};
		return data;
	}
}
