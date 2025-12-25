package com.omrbranch.day3;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class U0301 {

	private void t0301() {
		WebDriver driver = new ChromeDriver();
		driver.get("https://traininginomr.co.in/contact/");		
		driver.manage().window().maximize();

	//	WebElement txtId = driver.findElement(By.id("email"));
		//txtId.sendKeys("Greens Tech OMR Chennai");
		
	//	WebElement txtPassword = driver.findElement(By.id("pass"));
	//	txtPassword.sendKeys("Greens Tech OMR Chennai");

		driver.quit();
	}

	private void t0302() {
		WebDriver driver = new ChromeDriver();
		driver.get("https://traininginomr.co.in/contact/");		
		driver.manage().window().maximize();

	//	WebElement txtId = driver.findElement(By.id("email"));
		//txtId.sendKeys("Greens Tech OMR Chennai");
		
	//	WebElement txtPassword = driver.findElement(By.id("pass"));
	//	txtPassword.sendKeys("Greens Tech OMR Chennai");
		driver.quit();
	
	}
	
	public static void main(String[] args) {
		U0301 a = new U0301();
		a.t0301();
		a.t0302();
				
	}
}
