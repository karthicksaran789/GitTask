package com.omrbranch.day7;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class U0702 {

	public static void main(String[] args) {
		WebDriver driver = new ChromeDriver();
		driver.get("https://www.omrbranch.com/seleniumtraininginchennaiomr");
		driver.manage().window().maximize();
		
		WebElement txtCourses = driver.findElement(By.xpath("//a[text()='Courses ']"));
		
		Actions actions = new Actions(driver);
		
		actions.moveToElement(txtCourses).perform();
		
		WebElement lnkselenium = driver.findElement(By.xpath("(//a[text()='Selenium'])[1]"));
		lnkselenium.click();
		
		
		WebElement txtid = driver.findElement(By.id("email"));
		txtid.sendKeys("ks@123456");
		
		WebElement txtpass = driver.findElement(By.id("pass"));
		txtpass.sendKeys("vanakam");
		
		WebElement btn = driver.findElement(By.xpath("//input[@type='checkbox']"));
		btn.click();
		
		WebElement login = driver.findElement(By.xpath("(//button[@type='submit'])[1]"));
		login.click();	
		
		
		
		
		
		
		
		
		
	}

}
