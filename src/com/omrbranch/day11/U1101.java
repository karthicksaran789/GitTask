package com.omrbranch.day11;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class U1101 {

	private void t1101() {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://www.omrbranch.com/javatraininginchennaiomr");

		WebElement frame = driver.findElement(By.id("java-content"));
		driver.switchTo().frame("java-content");
		
		WebElement txtWords = driver.findElement(By.xpath("//h4[contains(text(),'Have Fun')]"));
		System.out.println(txtWords.getText());
		
		driver.quit();
		
	}

	private void t1102() {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://www.omrbranch.com/javatraininginchennaiomr");

		WebElement frame = driver.findElement(By.id("java-content"));
		driver.switchTo().frame("java-content");
		
		WebElement txtWords = driver.findElement(By.xpath("//h4[contains(text(),'Have Fun')]"));
		System.out.println(txtWords.getText());
		
		driver.switchTo().defaultContent();
		
		WebElement txtpara = driver.findElement(By.xpath("//p[contains(text(),'We undertake')]"));
		System.out.println(txtpara.getText());
		
		driver.quit();
		
	}

	public static void main(String[] args) {

		U1101 a = new U1101();
		a.t1101();
		a.t1102();
	}
}
