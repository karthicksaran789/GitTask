package com.omrbranch.day3;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class U0306 {
	private void t0308() {
		WebDriver driver = new ChromeDriver();
		driver.get("https://greeenstech.in/selenium-course-content.html");		
		driver.manage().window().maximize();

	//	WebElement txtFrom = driver.findElement(By.xpath("//input[@placeholder='Where from?']"));
		//txtFrom.sendKeys("Mumbai");

	//	WebElement txtTo = driver.findElement(By.xpath("//input[@placeholder='Where to?']"));
	//	txtTo.sendKeys("Chennai");
	//	//driver.quit();

	//	WebElement btnIn = driver.findElement(By.className("sc-dhKdcB jkDAfz flex-1"));
	//	btnIn.click();



	}

	public static void main(String[] args) {
		U0306 a = new U0306();
		a.t0308();
	}
}
