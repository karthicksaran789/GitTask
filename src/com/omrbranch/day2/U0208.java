package com.omrbranch.day2;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.edge.EdgeDriver;

public class U0208 {

	public static void main(String[] args) {
		WebDriver driver = new EdgeDriver();
		driver.get("https://www.redbus.in/");
		driver.manage().window().maximize();

		WebElement txtUserid = driver.findElement(By.xpath("//div[@class='placeHolderContainer___17236c'][1]"));
		txtUserid.sendKeys("greenstechchennaiomr@gmail.com");

		WebElement txtUserPassword = driver.findElement(By.id("pass"));
		txtUserPassword.sendKeys("Greens@123");
		
		
		
		

	}

}
