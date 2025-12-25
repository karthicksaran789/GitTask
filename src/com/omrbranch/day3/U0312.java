package com.omrbranch.day3;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class U0312 {
	private void t0314() {
		
		WebDriver driver = new ChromeDriver();
		driver.get("https://www.google.com/");		
		driver.manage().window().maximize();

		WebElement txtenter = driver.findElement(By.id("APjFqb"));
		txtenter.sendKeys("Greens tech omr");
		
		WebElement txtenter1 = driver.findElement(By.name("btnK"));
		txtenter1.click();
		
	}
	public static void main(String[] args) {
		U0312 a = new U0312();
		a.t0314();
	}
}
