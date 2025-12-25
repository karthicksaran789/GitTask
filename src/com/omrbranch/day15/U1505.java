package com.omrbranch.day15;

import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class U1505 {

	public static void main(String[] args) {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://www.snapdeal.com/");
		
		WebElement txtSearch = driver.findElement(By.id("inputValEnter"));
		txtSearch.sendKeys("iphone",Keys.ENTER);
		
		WebElement imgProduct = driver.findElement(By.xpath("(//img[@class='product-image '])[1]"));
		imgProduct.click();
		
		String parent = driver.getWindowHandle();
		
		Set<String> allWindows = driver.getWindowHandles();
		System.out.println(parent);
		System.out.println(allWindows);
		
		for (String child : allWindows) {
			if (!child.equals(allWindows)) {
				driver.switchTo().window(child);
			}
			
		}
		
		WebElement addCart = driver.findElement(By.id("add-cart-button-id"));

		
		WebElement price = driver.findElement(By.xpath("//span[@class='pdp-final-price']"));
		System.out.println("Price -" + price.getText());
		
		addCart.click();
		
		driver.quit();
		
		
	}

}
