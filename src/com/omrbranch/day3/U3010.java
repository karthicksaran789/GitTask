package com.omrbranch.day3;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class U3010 {
	private void t0312() {
		
		WebDriver driver = new ChromeDriver();
		driver.get("https://www.myntra.com/register");		
		driver.manage().window().maximize();

		WebElement txtenter = driver.findElement(By.xpath("//input[@autocomplete='new-password']"));
		txtenter.sendKeys("9092335820");
		
		WebElement btnenter = driver.findElement(By.xpath("//input[@type='checkbox']"));
		btnenter.click();
		
		WebElement btncon = driver.findElement(By.xpath("//div[contains(text(),'CONTINUE')]"));
		btncon.click();
	}
	public static void main(String[] args) {
		U3010 a = new U3010();
		a.t0312();
	}
}
