package com.omrbranch.day4;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class U0403 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		WebDriver driver = new ChromeDriver();
		driver.get("https://www.omrbranch.com/javatraininginchennaiomr");
		
		WebElement txtContent = driver.findElement(By.xpath("//p[contains(text(),'We undertake ')]"));
		String string = txtContent.getText();
		System.out.println(string);
		
		
		
	}

}
