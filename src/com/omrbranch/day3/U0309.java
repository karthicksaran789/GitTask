package com.omrbranch.day3;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class U0309 {
	private void t0311() {
	
	WebDriver driver = new ChromeDriver();
	driver.get("https://www.snapdeal.com/");		
	driver.manage().window().maximize();

	WebElement txtenter = driver.findElement(By.name("keyword"));
	txtenter.sendKeys("books");
	
	WebElement btnenter = driver.findElement(By.xpath("//button[@class='searchformButton col-xs-4 rippleGrey']"));
	btnenter.click();
	
}
public static void main(String[] args) {
	U0309 a = new U0309();
	a.t0311();
}
}
