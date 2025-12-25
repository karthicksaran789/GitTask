package com.omrbranch.day13;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class U1302 {

	public static void main(String[] args) {

		WebDriver driver = new ChromeDriver();
		driver.get("https://www.omrbranch.com/javatraininginchennaiomr");
		driver.manage().window().maximize();
		
		JavascriptExecutor js = (JavascriptExecutor) driver;
		
		WebElement scrollDown = driver.findElement(By.xpath("//span[contains(text(),'For Joining Automation')]"));
		js.executeScript("arguments[0].scrollIntoView(true)", scrollDown);
		
		WebElement txtPhone = driver.findElement(By.xpath("//a[contains(text(),'99441')]"));
		String text = txtPhone.getText();
		System.out.println(text);
		
		WebElement scrollUp = driver.findElement(By.xpath("//p[contains(text(),'We undertake')]"));
		js.executeScript("arguments[0].scrollIntoView(false)", scrollUp);
		
		String text2 = scrollUp.getText();
		System.out.println(text2);
		
		driver.quit();
		
	}

}
