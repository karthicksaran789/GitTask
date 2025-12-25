package com.omrbranch.day12;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class U1201 {

	public static void main(String[] args) {

		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://www.omrbranch.com/javatraininginchennaiomr");


		driver.switchTo().frame(1);		
		WebElement txtAuto = driver.findElement(By.xpath("//h2[contains(text(),'Automation')]"));
		System.out.println("Frame 1 -" + txtAuto.getText());

		
		driver.switchTo().frame(0);

		driver.switchTo().frame("oops");
		
		System.out.println("-------------------------------------");

		WebElement txtOops = driver.findElement(By.xpath("//p[contains(text(),'OOPS')]"));
		System.out.println("Frame 2 -" + txtOops.getText());
		
		System.out.println("--------------------------------------------");

		List<WebElement> list = driver.findElements(By.tagName("li"));
		for (WebElement oopsList : list) {
			System.out.println(oopsList.getText());
		}

		System.out.println("--------------------------------");
		
		driver.switchTo().parentFrame();

		WebElement txtcore = driver.findElement(By.xpath("//h4[contains(text(),'Core Java')]"));
		System.out.println(txtcore.getText());

		driver.switchTo().frame(1);

		WebElement txtcollections = driver.findElement(By.xpath("//p[contains(text(),'1.2')]"));
		System.out.println(txtcollections.getText());

		List<WebElement> collectionList = driver.findElements(By.tagName("li"));
		for (WebElement collections : collectionList) {
			System.out.println(collections.getText());

		}
		System.out.println("-----------------------------------------------");

		driver.switchTo().parentFrame();
		
		WebElement txtcore1 = driver.findElement(By.xpath("//h4[contains(text(),'Core Java')]"));
		System.out.println(txtcore1.getText());
		
		driver.switchTo().parentFrame();
		
		WebElement txtAuto1 = driver.findElement(By.xpath("//h2[contains(text(),'Automation')]"));
		System.out.println("Frame 1 -" + txtAuto1.getText());
		
		driver.quit();
		
	}

}
