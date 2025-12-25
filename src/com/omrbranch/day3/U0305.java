package com.omrbranch.day3;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class U0305 {

public static void main(String[] args) throws InterruptedException {
	

	WebDriver driver = new ChromeDriver();
	driver.get("https://www.cleartrip.com/");		
	driver.manage().window().maximize();

	WebElement txtFrom = driver.findElement(By.xpath("//input[@placeholder='Where from?']"));
	txtFrom.sendKeys("mumbai");
	Thread.sleep(500);
	WebElement btnfrm = driver.findElement(By.xpath("(//div[@class='fw-600'])[1]"));
	btnfrm.click();
	
	
	WebElement txtTo = driver.findElement(By.xpath("//input[@placeholder='Where to?']"));
	txtTo.sendKeys("chennai");
	Thread.sleep(500);
	WebElement btnTo = driver.findElement(By.xpath("//div[@class='fw-600']"));
	btnTo.click();
	//Thread.sleep(2000);
	
	WebElement btnIn = driver.findElement(By.xpath("//h4[contains(text(),'Search flights')]"));
	btnIn.click();



}


}
