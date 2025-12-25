package com.omrbranch.day14;

import java.io.File;
import java.io.IOException;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class U1405 {

	public static void main(String[] args) throws IOException {
			WebDriver driver = new ChromeDriver();
		driver.get("	https://www.omrbranch.com/softwaretestingtraininginchennaiomr");
		driver.manage().window().maximize();
			
		TakesScreenshot ts = (TakesScreenshot) driver;
		File screenshotAs = ts.getScreenshotAs(OutputType.FILE);
		File file = new File("C:\\Users\\Karthick Saran\\eclipse-workspace1\\OMRBranchSeleniumTasks_KarthickSaran\\screenshot\\file5.png");
		FileUtils.copyFile(screenshotAs, file);
		
	}

}
