package com.omrbranch.day5;

import org.jspecify.annotations.Nullable;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class U0504 {

	public static void main(String[] args) {
		
		WebDriver driver = new ChromeDriver();
		driver.get("https://www.omrbranch.com/softwaretestingtraininginchennaiomr");
		
		WebElement txtContactNo = driver.findElement(By.xpath("//input[@id='inlineFormInputGroup']"));

		boolean enabled = txtContactNo.isEnabled();
		System.out.println(enabled);
		
		if (enabled) {
			txtContactNo	.sendKeys("1234567890");
		} else {
			System.out.println("Not Enabled");
		}
		
		
		
		
		
		
		
		
		
		
		
	}
}
