package com.omrbranch.day15;

import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class U1501 {

	public static void main(String[] args) {

		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://www.amazon.in/");
		
		WebElement txtSearchbox = driver.findElement(By.id("twotabsearchtextbox"));
		txtSearchbox.sendKeys("iPhone 14+",Keys.ENTER);
		
		WebElement txtClick = driver.findElement(By.xpath("(//span[contains(text(),'Apple iPhone 14 (256 GB) - Starlight')])[1]"));
		txtClick.click();
		
		String parentWindow = driver.getWindowHandle();
		System.out.println(parentWindow);
		
		Set<String> allWindows = driver.getWindowHandles();
		System.out.println(allWindows);
		

		for (String childWindows : allWindows) {
			
			if (!childWindows.equals(allWindows)) {
				driver.switchTo().window(childWindows);
				
			}
		}
		
		WebElement btnCart = driver.findElement(By.id("add-to-cart-button"));
		

		JavascriptExecutor js = (JavascriptExecutor) driver;
		js.executeScript("arguments[0].click()", btnCart);
		
		driver.switchTo().window(parentWindow);
		driver.close();
			}

}
