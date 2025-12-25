package com.omrbranch.day4;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class U0401 {

	public static void main(String[] args) {
		WebDriver driver = new ChromeDriver();		
		driver.get("https://www.omrbranch.com/");
		
		WebElement a = driver.findElement(By.xpath("//span[text()=' 99441 52058']"));
		String a1 = a.getText();
		System.out.println(a1);
		
		WebElement b = driver.findElement(By.xpath("//a[@class='btn btn-contact']"));
		String b1 = b.getText();
		System.out.println(b1);
	}

}
