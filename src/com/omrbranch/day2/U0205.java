package com.omrbranch.day2;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;

public class U0205 {

	public static void main(String[] args) {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();

		driver.get("https://netbanking.hdfcbank.com/netbanking/");

		WebElement txtId = driver.findElement(By.name("fldLoginUserId"));
		txtId.sendKeys("greensomrbranch");

	}

}
