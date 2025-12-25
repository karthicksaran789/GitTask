package com.omrbranch.day2;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.edge.EdgeDriver;

public class U0201 {

	private void sub201() {
		WebDriver driver = new EdgeDriver();
		driver.get("https://omrbranch.com/");
		driver.manage().window().maximize();

		WebElement txtUserid = driver.findElement(By.id("email"));
		txtUserid.sendKeys("greenstechchennaiomr@gmail.com");

		WebElement txtUserPassword = driver.findElement(By.id("pass"));
		txtUserPassword.sendKeys("Greens@123");
		
	}
	
	
	public static void main(String[] args) {
		U0201 a = new U0201();
		a.sub201();

	}

}
