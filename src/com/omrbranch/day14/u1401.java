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

public class u1401 {

	public static void main(String[] args) throws IOException {
		WebDriver driver = new ChromeDriver();	
		driver.manage().window().maximize();
		driver.get("https://www.omrbranch.com/");

		driver.findElement(By.id("email")).sendKeys("karthick@789");
		driver.findElement(By.id("pass")).sendKeys("saran@789");

		driver.findElement(By.xpath("//button[contains(text(),'Login')]")).click();
		try {

			Thread.sleep(2000);

			WebElement exception = driver.findElement(By.xpath("//b[contains(text(),'User does not exist')]"));

			if (exception.isDisplayed()) {
				System.out.println("exeception is displayed");
			} else {
				System.out.println("exeception is NOT displayed");

			}

			TakesScreenshot ts = (TakesScreenshot) driver;
			File file = ts.getScreenshotAs(OutputType.FILE);
			System.out.println(file);

			File f = new File("C:\\Users\\Karthick Saran\\eclipse-workspace1\\OMRBranchSeleniumTasks_KarthickSaran\\screenshot\\file1.png");
			FileUtils.copyFile(file, f);

		} catch (Exception e) {
			System.out.println(e);
		}

		finally {
			driver.quit();
		}


	}

}
