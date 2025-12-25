package com.omrbranch.day4;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class U0407 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		WebDriver driver = new ChromeDriver();
		driver.get("https://traininginomr.co.in/");
		
		WebElement txtSec = driver.findElement(By.xpath("//h4[contains(text(),'Contact Us')]"));
		String text = txtSec.getText();
		System.out.println(text);
		
		WebElement txtSec1 = driver.findElement(By.xpath("//p[contains(text(),'19')]"));
		String text1 = txtSec1.getText();
		System.out.println(text1);
		
		WebElement txtSec2 = driver.findElement(By.xpath("//span[contains(text(),'91-')]"));
		String text2 = txtSec2.getText();
		System.out.println(text2);
	}

}
