package com.utilities;

import java.io.File;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.io.FileHandler;

import com.Base.BaseClass;

public class MyScreenShots extends BaseClass{

	public static String getInstance(String name) throws Exception
	{
		String path=System.getProperty("user.dir")+"\\MyScreenShots\\"+name+"png";
		TakesScreenshot tks=(TakesScreenshot)driver;
		File source=tks.getScreenshotAs(OutputType.FILE);
		File target= new File(path);
		FileHandler.copy(source, target);
		return path;
		
	}
}
