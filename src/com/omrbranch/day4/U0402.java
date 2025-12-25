package com.omrbranch.day4;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class U0402 {

	public static void main(String[] args) {

		WebDriver driver = new ChromeDriver();
		driver.get("https://www.omrbranch.com/apitestingtraininginchennaiomr");
		
		WebElement txtName = driver.findElement(By.xpath("//h2[contains(text(),'Register -')]"));
		String text = txtName.getText();
		System.out.println(text);
	}

}
