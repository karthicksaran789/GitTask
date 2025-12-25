package com.omrbranch.day8;

import java.awt.Desktop.Action;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class U0801 {

	public static void main(String[] args) {

		WebDriver driver = new ChromeDriver();
		driver.get("https://www.omrbranch.com/softwaretestingtraininginchennaiomr");
		driver.manage().window().maximize();
		
		WebElement btndouble = driver.findElement(By.xpath("//button[contains(text(),'Double click')]"));
		
		Actions actions = new Actions(driver);
		actions.doubleClick(btndouble).perform();
		
		Alert al = driver.switchTo().alert();
		al.accept();
		
		
		
		
		
		
		
		
	}

}
