package com.omrbranch.day5;

import org.jspecify.annotations.Nullable;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class U0505 {

	public static void main(String[] args) {

		WebDriver driver= new ChromeDriver();
		driver.get("https://www.omrbranch.com/");
		
		WebElement btnR = driver.findElement(By.xpath("//input[@type='checkbox']"));
		btnR.click();
		
		String domProperty = btnR.getDomProperty("value");
		System.out.println(domProperty);
		
		boolean selected = btnR.isSelected();
		System.out.println(selected);
		
		
		
		
		
		
		
		
		
		
		
		
		
		
	}

}
