package com.omrbranch.day3;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class U0307 {

	public static void main(String[] args) throws InterruptedException {
		
		WebDriver driver = new ChromeDriver();
		driver.get("https://www.redbus.in.");		
		driver.manage().window().maximize();

		WebElement txtId = driver.findElement(By.xpath("//div[contains(text(),'From')]"));
		boolean enabled = txtId.isEnabled();
		System.out.println(enabled);
		txtId.click();
		
		txtId.sendKeys("c");
		Thread.sleep(3000);

		WebElement txtPassword = driver.findElement(By.xpath("(//div[@class='label___9f9f41 '])[2]"));
		txtPassword.click();
		txtPassword.sendKeys("salem");
		

		WebElement btnIn = driver.findElement(By.xpath("//button[@value='1']"));
		btnIn.click();



	}

	
}
