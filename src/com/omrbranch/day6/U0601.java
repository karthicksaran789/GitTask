package com.omrbranch.day6;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class U0601 {

	public static void main(String[] args) throws InterruptedException {

	WebDriver driver = new ChromeDriver();
	driver.get("https://www.omrbranch.com/");
	driver.manage().window().maximize();
	

	WebElement txtSignup = driver.findElement(By.xpath("//a[contains (text(),'Signup here')]"));
	txtSignup.click();
	
	Thread.sleep(6000);
	
	WebElement Fname = driver.findElement(By.name("first_name"));
	Fname.sendKeys("ks");
	
	
	}

}
