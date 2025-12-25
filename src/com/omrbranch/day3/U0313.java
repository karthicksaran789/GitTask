package com.omrbranch.day3;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class U0313 {
	private void t0315() {
		
		WebDriver driver = new ChromeDriver();
		driver.get("https://www.youtube.com/");		
		driver.manage().window().maximize();

		WebElement txtenter = driver.findElement(By.xpath("(//div[@class='yt-spec-touch-feedback-shape__fill'])[3]"));
		txtenter.click();
		
		WebElement btnenter = driver.findElement(By.id("identifierId"));
		btnenter.sendKeys("ks@123");
		
		WebElement element = driver.findElement(By.xpath("(//span[@jsname='V67aGc'])[2]"));
		element.click();
		
	}
	public static void main(String[] args) {
		U0313 a = new U0313();
		a.t0315();
	}
}
