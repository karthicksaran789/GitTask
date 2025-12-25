package com.omrbranch.day2;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class U0207 {

	public static void main(String[] args) {

	WebDriver driver = new ChromeDriver();
	driver.get("https://www.icicibank.com/");
	driver.manage().window().maximize();
	
	WebElement a = driver.findElement(By.id("genericpage-0c9f864cf1"));
a.sendKeys("Education Loan");

	
	
	
	}

}
