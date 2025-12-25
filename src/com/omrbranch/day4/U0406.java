package com.omrbranch.day4;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class U0406 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		WebDriver driver = new ChromeDriver();
		driver.get("https://www.omrbranch.com/softwaretestingtraininginchennaiomr");
		
		WebElement txtSec = driver.findElement(By.xpath("//h1[text()='For Joining Automation Course']"));
		String text = txtSec.getText();
		System.out.println(text);
		
		WebElement txtSec1 = driver.findElement(By.xpath("//p[contains(text(),'Please Contact')]"));
		String text1 = txtSec1.getText();
		System.out.println(text1);
	}

}
