package com.omrbranch.day12;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class U1202 {

	public static void main(String[] args) {

		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://www.omrbranch.com/javatraininginchennaiomr");
		
		driver.switchTo().frame(1);
		
		WebElement txtAuto = driver.findElement(By.xpath("//h2[contains(text(),'Auto')]"));
		System.out.println("Frame 1 -" + txtAuto.getText());
		
		driver.switchTo().frame(1);
		
		driver.switchTo().frame(0);
		
		WebElement txtActions = driver.findElement(By.xpath("//p[contains(text(),'Actions')]"));
		System.out.println(txtActions.getText());
		
		List<WebElement> lists = driver.findElements(By.tagName("li"));
		for (int i = 0; i < lists.size() ; i++) {
		
			System.out.println(lists.get(i).getText());
						
		}
		
		
		
		
		
		
		
		
		
		
		
		
	}

}
