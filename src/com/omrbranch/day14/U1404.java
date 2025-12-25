package com.omrbranch.day14;

import java.io.File;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.By;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class U1404 {

	public static void main(String[] args) throws InterruptedException {
		
		WebDriver driver = new ChromeDriver();
		driver.get("https://www.omrbranch.com/apitestingtraininginchennaiomr");
		driver.manage().window().maximize();

		try {

			driver.findElement(By.id("first_name")).sendKeys("Karthick");
			
			driver.findElement(By.id("last_name")).sendKeys("Saran");
			
			driver.findElement(By.id("email")).sendKeys("sarankarthick167@gmail.com");
			
			driver.findElement(By.xpath("//textarea[@class='form-control address']")).sendKeys("155/48, kambar street, near thirunagar");
			
			driver.findElement(By.id("phone")).sendKeys("90923335820");
			
			driver.findElement(By.id("male")).click();
			
			driver.findElement(By.xpath("(//input[@class='form-check-input'])[3]")).click();
			
			driver.findElement(By.id("submitbtn")).click();
			
			TakesScreenshot ts = (TakesScreenshot) driver;
			File screenshotAs = ts.getScreenshotAs(OutputType.FILE);
			File file = new File("C:\\Users\\Karthick Saran\\eclipse-workspace1\\OMRBranchSeleniumTasks_KarthickSaran\\screenshot\\file4.png");
			FileUtils.copyFile(screenshotAs, file);
			
			
			
		} catch (Exception e) {
			System.out.println(e);
		}finally {
			Thread.sleep(5000);
			driver.quit();
		}
	}

}
