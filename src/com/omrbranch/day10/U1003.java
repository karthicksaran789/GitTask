package com.omrbranch.day10;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;


public class U1003 {
	private void t1007() {
		WebDriver driver = new ChromeDriver();
		driver.get("https://www.omrbranch.com/");
		driver.manage().window().maximize();
		
		WebElement btnsignup = driver.findElement(By.xpath("//a[contains(text(),'Signup')]"));
		btnsignup.click();
		
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		
		Select selectday = new Select(driver.findElement(By.name("day")));
		Select selectmonth = new Select (driver.findElement(By.name("month")));
		Select selectyear = new Select (driver.findElement(By.name("year")));
		
		String day = selectday.getFirstSelectedOption().getText();
		String month = selectmonth.getFirstSelectedOption().getText();
		String year = selectyear.getFirstSelectedOption().getText();
		
		if (day.equals("Day")) {
			System.out.println("correct");
		} else {
			System.out.println("incorrect");
		}if (month.equals("Month")) {
			System.out.println("correct");

		} else {
			System.out.println("incorrect");

		}if (year.equals("Year")) {
			System.out.println("correct");

		} else {
			System.out.println("incorrect");

		}
	}
		
	public static void main(String[] args) {
		U1003 a = new U1003();
		a.t1007();
	}	
		
		
		
		
		
	

}
