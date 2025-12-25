package com.omrbranch.day5;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class U0501 {

	public static void main(String[] args) {
		
		WebDriver driver = new ChromeDriver();
		driver.get("https://www.omrbranch.com/");
		
		String expValue = "Greens tech";
		
		WebElement txtId = driver.findElement(By.id("email"));
		txtId.sendKeys(expValue);
		
		String actValue =txtId.getDomProperty("value");
		System.out.println(actValue);
		
		if (expValue.equals(actValue)) {
			System.out.println("valid");
		} else {
			System.out.println("Invalid");
		}
		
		String expValue1 = "123455";
		
		WebElement txtPassword = driver.findElement(By.id("pass"));
		txtPassword.sendKeys(expValue1);
		
		
		
		String actValue1 =txtPassword.getDomProperty("value");
		System.out.println(actValue1);
		
		if (expValue.equals(actValue)) {
			System.out.println("valid");
		} else {
			System.out.println("Invalid");
		}
		
		
	}

}
