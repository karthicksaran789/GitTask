package com.omrbranch.day3;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class U0304 {

	
	private void t0306() {
		WebDriver driver = new ChromeDriver();
		driver.get("https://www.facebook.com/");		
		driver.manage().window().maximize();

		WebElement txtId = driver.findElement(By.id("email"));
	txtId.sendKeys("Greens Tech OMR Chennai");
		
		WebElement txtPassword = driver.findElement(By.id("pass"));
		txtPassword.sendKeys("Greens@123");
		//driver.quit();
	
		WebElement btnIn = driver.findElement(By.xpath("//button[@value='1']"));
		btnIn.click();
			
		
		
	}
	
	public static void main(String[] args) {
		U0304 a = new U0304();
		a.t0306();
}
}
