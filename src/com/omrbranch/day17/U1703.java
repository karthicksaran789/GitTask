package com.omrbranch.day17;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class U1703 {

	public static void main(String[] args) {
		WebDriver driver= new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://demo.guru99.com/test/write-xpath-table.html");
		
		WebElement table = driver.findElement(By.xpath("//table"));
		
		List<WebElement> rows = table.findElements(By.tagName("tr"));
		for (WebElement row : rows) {
			System.out.println(row.getText());
			
		}
		
		System.out.println("Total no. of rows -" + rows.size());
		
		driver.quit();
		
	}

}
