package com.omrbranch.day7;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class U0705 {

	public static void main(String[] args) {
		WebDriver driver = new ChromeDriver();
		driver.get("https://www.meesho.com/");
		driver.manage().window().maximize();
		
		WebElement txtfashion = driver.findElement(By.xpath("//span[contains(text(),'Home & Kitchen')]"));
		Actions actions = new Actions(driver);
		actions.moveToElement(txtfashion).perform();	

		WebElement txtdecor = driver.findElement(By.xpath("//p[contains(text(),'All Home Decor')]"));
		txtdecor.click();
		
	}

}
