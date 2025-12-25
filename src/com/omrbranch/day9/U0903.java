package com.omrbranch.day9;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class U0903 {

	public static void main(String[] args) {
		WebDriver driver = new ChromeDriver();
		driver.get("https://www.omrbranch.com/softwaretestingtraininginchennaiomr");
		driver.manage().window().maximize();
		
		WebElement btndouble = driver.findElement(By.xpath("//button[contains(text(),'Click to see')]"));
		
		Actions actions = new Actions(driver);
		actions.click(btndouble).perform();
		
		Alert al = driver.switchTo().alert();
		al.accept();
		
		WebElement txt = driver.findElement(By.xpath("//h6[contains(text(),'You pressed ok')]"));
		String text = txt.getText();
		System.out.println(text);

		
		
	}

}
