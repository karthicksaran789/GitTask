package com.omrbranch.day17;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class U1702 {

	public static void main(String[] args) {
		WebDriver driver= new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://demo.guru99.com/test/write-xpath-table.html");
		
		WebElement table = driver.findElement(By.xpath("//table"));
		
		 WebElement topRow = driver.findElement(By.xpath("(//tr)[1]"));
		 
		 List<WebElement> list = topRow.findElements(By.xpath
				 (".//th|.//td"));
		 
		for (WebElement oneRow : list) {
			System.out.println(oneRow.getText());
		}
		
		
		driver.quit();
	}

}
