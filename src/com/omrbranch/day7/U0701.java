package com.omrbranch.day7;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class U0701 {
	public static void main(String[] args) {
		WebDriver driver = new ChromeDriver();
		driver.get("https://www.omrbranch.com/seleniumtraininginchennaiomr");
		driver.manage().window().maximize();
		
		WebElement txtString = driver.findElement(By.xpath("//a[contains(text(),'String')]"));
		WebElement txtSpace1 = driver.findElement(By.xpath("(//li[@class='placeholder'])[1]"));
		
		Actions actions1 = new Actions(driver);
		actions1.dragAndDrop(txtString, txtSpace1).perform();
		
		
		WebElement txtActions = driver.findElement(By.xpath("//a[contains(text(),'List')]"));
		WebElement txtSpace2 = driver.findElement(By.xpath("(//li[@class='placeholder'])[2]"));
		
		//Actions actions2 = new Actions(driver);
		actions1.dragAndDrop(txtActions, txtSpace2).perform();
		
		
		
		
		
		
		
	}

}
