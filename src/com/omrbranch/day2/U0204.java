package com.omrbranch.day2;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class U0204 {

	
	public static void main(String[] args) throws InterruptedException {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();


		
		driver.get("https://www.instagram.com/");
		Thread.sleep(3000);
		WebElement txtUsername = driver.findElement(By.xpath("//input[@name='username']"));
		txtUsername.sendKeys("azar vm");

		WebElement txtUserid = driver.findElement(By.xpath("//input[@type='password']"));
		txtUserid.sendKeys("Greens@123");



	}
	}


