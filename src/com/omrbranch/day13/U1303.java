package com.omrbranch.day13;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class U1303 {

	private void t1304() {
		
		WebDriver driver = new ChromeDriver();
		driver.get("https://www.omrbranch.com/seleniumtraininginchennaiomr");
		driver.manage().window().maximize();
		
		JavascriptExecutor js = (JavascriptExecutor) driver;
		
		WebElement btn = driver.findElement(By.id("display-watch"));
		js.executeScript("arguments[0].scrollIntoView(true)", btn);
		
		js.executeScript("arguments[0].click()", btn);
		System.out.println(btn.isDisplayed());
		
		driver.quit();
		
	}

	private void t1305() {
		WebDriver driver = new ChromeDriver();
		driver.get("https://www.omrbranch.com/seleniumtraininginchennaiomr");
		driver.manage().window().maximize();
		
		JavascriptExecutor js = (JavascriptExecutor) driver;
		
		WebElement scrollDown = driver.findElement(By.xpath("//h4[contains(text(),'Section 3')]"));
		js.executeScript("arguments[0].scrollIntoView(true)", scrollDown);
		
		
		WebElement txtContact = driver.findElement(By.xpath("//h5[contains(text(),'contact field')]"));
		js.executeScript("arguments[0].setAttribute('value','9092335820')", txtContact);
		System.out.println(	txtContact.isEnabled());	
		System.out.println(txtContact.isSelected());
		
		driver.quit();
	}
	public static void main(String[] args) {
		U1303 a = new U1303();
		a.t1304();
		a.t1305();
	}
}
