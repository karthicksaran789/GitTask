package com.omrbranch.day14;

import java.io.File;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.By;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class U1403 {

	public static void main(String[] args) throws InterruptedException {
		WebDriver driver = new ChromeDriver();
		driver.get("https://www.omrbranch.com/seleniumtraininginchennaiomr");
		driver.manage().window().maximize();

		try {


			WebElement String = driver.findElement(By.xpath("//a[contains(text(),'String')]"));
			WebElement place1 = driver.findElement(By.xpath("(//li[@class='placeholder'])[1]"));

			Actions actions = new Actions(driver);
			actions.dragAndDrop(String, place1).perform();

			WebElement lists = driver.findElement(By.xpath("//a[contains(text(),' List ')] "));
			WebElement place2 = driver.findElement(By.xpath("(//li[@class='placeholder'])[2]"));

			Actions act = new Actions(driver);
			act.dragAndDrop(lists, place2).perform();
			

			TakesScreenshot ts = (TakesScreenshot) driver;
			File screenshotAs = ts.getScreenshotAs(OutputType.FILE);
			File file = new File("C:\\Users\\Karthick Saran\\eclipse-workspace1\\OMRBranchSeleniumTasks_KarthickSaran\\screenshot\\file3.png");
			FileUtils.copyFile(screenshotAs, file);


		} catch (Exception e) {
			System.out.println(e);
		}finally {
			Thread.sleep(4000);
			driver.quit();
		}
	}

}
