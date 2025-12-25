package com.omrbranch.day8;

import java.awt.Desktop.Action;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class U0802 {

	public static void main(String[] args) {

		WebDriver driver = new ChromeDriver();
		driver.get("https://www.omrbranch.com/softwaretestingtraininginchennaiomr");
		driver.manage().window().maximize();
		
		WebElement btnrhtcl = driver.findElement(By.xpath("//button[contains(text(),'Right click')]"));
		
		Actions actions= new Actions(driver);
		actions.contextClick(btnrhtcl).perform();
		
		Alert alert = driver.switchTo().alert();
		
		alert.sendKeys("16/7/98");
		alert.accept();
		
		
		
		
		
		
		
		
		
		
		
		
		
		
	}

}
