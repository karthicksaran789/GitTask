package com.omrbranch.day3;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class U0302 {
	private void t0303() {
		WebDriver driver = new ChromeDriver();
		driver.get("https://www.omrbranch.com/apitestingtraingtraininginchennaiomr");		
		driver.manage().window().maximize();

	//	WebElement txtId = driver.findElement(By.id("email"));
		//txtId.sendKeys("Greens Tech OMR Chennai");
		
	//	WebElement txtPassword = driver.findElement(By.id("pass"));
	//	txtPassword.sendKeys("Greens Tech OMR Chennai");

		driver.quit();
	}

	private void t0304() {
		WebDriver driver = new ChromeDriver();
		driver.get("https://www.omrbranch.com/apitestingtraingtraininginchennaiomr");		
		driver.manage().window().maximize();

	//	WebElement txtId = driver.findElement(By.id("email"));
		//txtId.sendKeys("Greens Tech OMR Chennai");
		
	//	WebElement txtPassword = driver.findElement(By.id("pass"));
	//	txtPassword.sendKeys("Greens Tech OMR Chennai");
		driver.quit();
	
	}
	
	public static void main(String[] args) {
		U0302 a = new U0302();
		a.t0303();
		a.t0304();
				
	}


}
