package com.omrbranch.day2;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class U0206 {

	public static void main(String[] args) {
		WebDriver driver = new ChromeDriver();
		driver.get("https://www.google.com/");		
		driver.manage().window().maximize();

		WebElement txtId = driver.findElement(By.id("APjFqb"));
		txtId.sendKeys("Greens Tech OMR Chennai");

	}

}
