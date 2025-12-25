package com.omrbranch.day10;

import java.time.Duration;
import java.util.Iterator;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;



public class U1001 {
	
	public static void t1001() {
		WebDriver driver = new ChromeDriver();
		driver.get("https://www.omrbranch.com/");
		driver.manage().window().maximize();

		WebElement btnsignup = driver.findElement(By.xpath("//a[contains(text(),'Signup here')]"));
		btnsignup.click();

		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		
		WebElement ddnday = driver.findElement(By.xpath("//select[@name='day']"));
		Select select = new Select (ddnday);
		select.selectByIndex(3);
		
		WebElement ddnmonth = driver.findElement(By.xpath("//select[@name='month']"));
		Select selectmonth = new Select (ddnmonth);
		selectmonth.selectByIndex(3);

		WebElement ddnyear = driver.findElement(By.xpath("//select[@name='year']"));
		Select selectyear = new Select (ddnyear);
		selectyear.selectByIndex(16);
		
		driver.quit();
	}
	
	public static void t1002() {
		WebDriver driver = new ChromeDriver();
		driver.get("https://www.omrbranch.com/");
		driver.manage().window().maximize();
		
		WebElement btnsignup = driver.findElement(By.xpath("//a[contains(text(),'Signup here')]"));
		btnsignup.click();

		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		
		
		WebElement ddnmonth = driver.findElement(By.xpath("//select[@name='month']"));
		Select selectmonth = new Select (ddnmonth);
		List<WebElement> options = selectmonth.getOptions();
		for (int i = 1; i < options.size(); i++) {
			WebElement webElement = options.get(i);
			String text = webElement.getText();
			System.out.println(text);
			
		}
		
	}

	public static void main(String[] args) {
	//	U1001.t1001();
		U1001.t1002();

	}

}
