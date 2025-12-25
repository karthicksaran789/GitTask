package com.omrbranch.day3;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class U0303 {
	private void t0305() {
		WebDriver driver = new ChromeDriver();
		driver.get("https://www.amazon.com/");		
		driver.manage().window().maximize();

	WebElement btnIn = driver.findElement(By.xpath("//button[@type='submit']"));
		btnIn.click();
		
	WebElement txtword = driver.findElement(By.xpath("//input[@type='text']"));
		txtword.sendKeys("iphone");
	
		WebElement btnGo = driver.findElement(By.xpath("//input[@type='submit']"));
		btnGo.click();

	//	driver.quit();
	}

	
	
	public static void main(String[] args) {
		U0303 a = new U0303();
		a.t0305();
	}		

}
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	