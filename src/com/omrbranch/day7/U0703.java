package com.omrbranch.day7;

import org.jspecify.annotations.Nullable;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class U0703 {

	public static void main(String[] args) throws InterruptedException {
		
		WebDriver driver = new ChromeDriver();
		driver.get("https://www.amazon.in/");
		driver.manage().window().maximize();
		
		WebElement btn = driver.findElement(By.xpath("//button[@type='submit']"));
		btn.click();
		
		WebElement lnkPrime = driver.findElement(By.id("nav-link-amazonprime"));
		
		Actions actions = new Actions(driver);
		actions.moveToElement(lnkPrime).perform();
		
		Thread.sleep(3000);
		
		WebElement lnkJoin = driver.findElement(By.xpath("//a[contains(text(),'Join Prime Now')]"));
		lnkJoin.click();
		
		WebElement lnkSubmit = driver.findElement(By.xpath("(//input[@type='submit'])[2]"));
		lnkSubmit.click();
		
		WebElement signin = driver.findElement(By.xpath("//h1[contains(text(),'Sign in')]"));
		String text = signin.getText();
		System.out.println(text);
		
		
		
		
		
		
	}

}
