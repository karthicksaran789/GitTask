package com.omrbranch.day13;

import org.jspecify.annotations.Nullable;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class U1301 {

	public void t1301() throws InterruptedException {
		WebDriver driver = new ChromeDriver();
		driver.get("https://www.omrbranch.com/seleniumtraininginchennaiomr");
		driver.manage().window().maximize();
		
		JavascriptExecutor js = (JavascriptExecutor) driver;
		
		WebElement down = driver.findElement(By.xpath("//h4[contains(text(),'Section 2')]"));
		 js.executeScript("arguments[0].scrollIntoView(true)", down);
		 
		 WebElement date = driver.findElement(By.xpath("//button[contains(text(),'current date')]"));
		 boolean b = date.isDisplayed();
		 System.out.println(b);
		 
		 Thread.sleep(2000);
		 
		 WebElement down2 = driver.findElement(By.xpath("//h4[contains(text(),'Section 3')]"));
		 js.executeScript("arguments[0].scrollIntoView(true)", down2);
		 
		 WebElement clock = driver.findElement(By.xpath("//h5[contains(text(),'display clock')]"));
		 boolean c = clock.isDisplayed();
		 System.out.println(c);
		
		 Thread.sleep(2000);

		driver.quit();
		
			}
	
	public void t1302() {
		WebDriver driver = new ChromeDriver();
		driver.get("https://www.omrbranch.com/seleniumtraininginchennaiomr");
		driver.manage().window().maximize();
		
		JavascriptExecutor js = (JavascriptExecutor) driver;
		
		WebElement scrolldown = driver.findElement(By.xpath("//h4[contains(text(),'Section 2')]"));
		js.executeScript("arguments[0].scrollIntoView(true)", scrolldown);
		
		WebElement section2 = driver.findElement(By.xpath("//h4[contains(text(),'Section 2')]"));
		System.out.println(section2.isDisplayed());
		
		WebElement scrollup = driver.findElement(By.xpath("//h4[contains(text(),'Section 1')]"));
		js.executeScript("arguments[0].scrollIntoView(false)", scrollup);
		
		WebElement up = driver.findElement(By.xpath("//a[contains(text(),'Enum')]"));
		System.out.println(up.isDisplayed());

		driver.quit();
		
		
	}
	
	
	
	
	
	
	
	
	
	
	
	
	public static void main(String[] args) throws InterruptedException {
		U1301 a = new U1301();
		a.t1301();
		a.t1302();
	}

}
