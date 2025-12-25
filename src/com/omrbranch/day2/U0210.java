package com.omrbranch.day2;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class U0210 {

	public static void main(String[] args) {
		WebDriver driver = new ChromeDriver();
		driver.get("https://www.facebook.com/");		
		driver.manage().window().maximize();

		WebElement txtId = driver.findElement(By.id("email"));
		txtId.sendKeys("Greens Tech OMR Chennai");
		
		WebElement txtPassword = driver.findElement(By.id("pass"));
		txtPassword.sendKeys("Greens Tech OMR Chennai");


	}

}
