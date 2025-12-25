package com.omrbranch.day15;

import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class U1503 {

	public static void main(String[] args) {

		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://www.amazon.in/");
		
		WebElement txtSearchbox = driver.findElement(By.id("twotabsearchtextbox"));
		txtSearchbox.sendKeys("iphone X", Keys.ENTER);
		
		WebElement lnkiphone = driver.findElement(By.xpath("//span[contains(text(),'Apple iPhone 15 (128 GB) - Black')]"));
		lnkiphone.click();
		String windowHandle = driver.getWindowHandle();
		
		Set<String> allWindows = driver.getWindowHandles();
		System.out.println(allWindows);
		 
		for (String childWindow : allWindows) {
			if (!allWindows.equals(windowHandle)) {
				driver.switchTo().window(childWindow);
			}
		}
		
		WebElement txtcontent = driver.findElement(By.xpath("(//span[contains(text(),'52,990')])[8]"));
		System.out.println("Price -" +txtcontent.getText());
		
		driver.quit();
	}

}
