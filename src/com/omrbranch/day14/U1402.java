package com.omrbranch.day14;

import java.io.File;
import java.io.IOException;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.By;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class U1402 {

	public static void main(String[] args) throws IOException {
		WebDriver driver = new ChromeDriver();
		driver.get("https://www.omrbranch.com/javatraininginchennaiomr");
		driver.manage().window().maximize();
		
		WebElement locator = driver.findElement(By.xpath("//p[contains(text(),'We undertake ')]"));
		
		File screenshotAs = locator.getScreenshotAs(OutputType.FILE);
		
		FileUtils.copyFile(screenshotAs, new File("C:\\Users\\Karthick Saran\\eclipse-workspace1\\OMRBranchSeleniumTasks_KarthickSaran\\screenshot\\file2.png"));
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
	}

}
