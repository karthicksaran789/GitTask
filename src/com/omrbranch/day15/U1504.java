package com.omrbranch.day15;

import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class U1504 {

	public static void main(String[] args) {

		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://www.flipkart.com/");
		
		JavascriptExecutor js = (JavascriptExecutor) driver;
		
		WebElement searchPlace = driver.findElement(By.xpath("//input[@name='q']"));
		
		js.executeScript("arguments[0].setAttribute('value','iphone')",searchPlace);
		
		
		
		WebElement lnkiphone = driver.findElement(By.xpath("//div[contains(text(),'Apple iPhone 14 (Starlight, 128 GB)')]"));
		lnkiphone.clear();
		
		Set<String> allWindows = driver.getWindowHandles();
		for (String childWindow : allWindows) {
			if (!childWindow.equals(driver.getWindowHandle())) {
				driver.switchTo().window(childWindow);				
			}
		}
		
		WebElement cost = driver.findElement(By.xpath("(//div[contains(text(),'₹54,900')])[1]"));
		System.out.println("price of iphone -"+ cost.getText());
		
	}

}
