package com.omrbranch.day3;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class U0311 {
	private void t0313() {
		WebDriver driver = new ChromeDriver();
		driver.get("https://www.swiggy.com/");		
		driver.manage().window().maximize();

		WebElement txtenter = driver.findElement(By.id("location"));
		txtenter.sendKeys("chennai");
		
		
	//	WebElement btnenter = driver.findElement(By.className("searchtextSpam"));
	//	btnenter.click();
		
	}
	public static void main(String[] args) {
		U0311 a = new U0311();
		a.t0313();
	}
}
