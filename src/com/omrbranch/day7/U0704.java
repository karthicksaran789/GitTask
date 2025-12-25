package com.omrbranch.day7;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class U0704 {

	public static void main(String[] args) {
		WebDriver driver = new ChromeDriver();
		driver.get("https://www.flipkart.com/");
		driver.manage().window().maximize();
		
		WebElement txtfashion = driver.findElement(By.xpath("//span[contains(text(),'Fashion')]"));
		txtfashion.click();
	
		WebElement txtkids = driver.findElement(By.xpath("//span[contains(text(),'Baby & Kids')]"));
		Actions actions = new Actions(driver);
		actions.moveToElement(txtkids).perform();
		
		
		}

}
