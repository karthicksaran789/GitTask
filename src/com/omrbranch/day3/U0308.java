package com.omrbranch.day3;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class U0308 {
	private void t0310() {


		WebDriver driver = new ChromeDriver();
		driver.get("https://www.flipkart.com/");		
		driver.manage().window().maximize();
		
		WebElement element = driver.findElement(By.xpath("//span[contains(text(),'Login')]"));
		element.click();
		
		WebElement element2 = driver.findElement(By.xpath("(//input[@type='text'])[2]"));
		element2.sendKeys("9092335820");
		
		WebElement element3 = driver.findElement(By.xpath("//button[contains(text(),'Request OTP')]"));
		element3.click();

}
	public static void main(String[] args) {
		U0308 a = new U0308();
		a.t0310();
	}
}
