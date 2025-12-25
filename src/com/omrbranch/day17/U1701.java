package com.omrbranch.day17;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class U1701 {

	public static void main(String[] args) {
		WebDriver driver= new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://demo.guru99.com/test/write-xpath-table.html");
		
		WebElement tableTag = driver.findElement(By.xpath("//table"));
		
		List<WebElement> rows = driver.findElements(By.tagName("tr"));	
		for (WebElement row : rows) {
			List<WebElement> cols = driver.findElements(By.tagName("td"));
			for (WebElement col : cols) {
				System.out.println(col.getText() + "\t");
			}
			System.out.println();
		}
		driver.quit();
				
		
	}
}
