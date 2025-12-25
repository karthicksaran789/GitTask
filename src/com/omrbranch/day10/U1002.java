package com.omrbranch.day10;

import java.time.Duration;
import java.util.Iterator;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;


public class U1002 {

	private void t1003() {
		WebDriver driver = new ChromeDriver();
		driver.get("https://www.omrbranch.com/");
		driver.manage().window().maximize();

		WebElement btnsignup = driver.findElement(By.xpath("//a[contains(text(),'Signup')]"));
		btnsignup.click();

		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));

		WebElement Monthelement = driver.findElement(By.name("month"));

		Select monthddn = new Select(Monthelement);
		List<WebElement> options = monthddn.getOptions();
		for (int i = 1; i < options.size(); i += 2) {
			WebElement webElement = options.get(i);
			String text = webElement.getText();
			System.out.println(text);
		}

		driver.quit();	
	}

	private void t1004() {
		WebDriver driver = new ChromeDriver();
		driver.get("https://www.omrbranch.com/");
		driver.manage().window().maximize();

		WebElement btnsignup = driver.findElement(By.xpath("//a[contains(text(),'Signup')]"));
		btnsignup.click();

		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));

		WebElement Monthelement = driver.findElement(By.name("month"));

		Select montheven = new Select(Monthelement);
		List<WebElement> options = montheven.getOptions();
		for (int i = 0; i < options.size(); i+=2) {
			WebElement webElement = options.get(i);
			String text = webElement.getText();
			System.out.println(text);
		}
		driver.quit();
	}

	private void t1005() {
		WebDriver driver = new ChromeDriver();
		driver.get("https://www.omrbranch.com/");
		driver.manage().window().maximize();

		WebElement btnsignup = driver.findElement(By.xpath("//a[contains(text(),'Signup')]"));
		btnsignup.click();

		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));

		WebElement Monthelement = driver.findElement(By.name("month"));

		Select monthprime = new Select(Monthelement);
		List<WebElement> options = monthprime.getOptions();
		for (int num = 2; num <= options.size(); num++) {
			boolean isPrime = true;

			for (int i = 2; i <= Math.sqrt(num); i++) {
				if (num % i == 0) {
					isPrime = false;
					break;
				}
			}
			if (isPrime) {
				String text = options.get(num).getText();
				System.out.println(text);
			}
		}
		driver.quit();
	}


	private void t1006() {
		WebDriver driver = new ChromeDriver();
		driver.get("https://www.omrbranch.com/");
		driver.manage().window().maximize();

		WebElement btnsignup = driver.findElement(By.xpath("//a[contains(text(),'Signup')]"));
		btnsignup.click();

		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));

		WebElement Yearelement = driver.findElement(By.name("year"));

		Select year = new Select(Yearelement);

		List<WebElement> options = year.getOptions();
		String text = options.get(1).getText();
		String text2 = options.get(options.size() - 1).getText();
		if (text.equals("1975")) {
			System.out.println(text);

		} 
		if (text2.equals("2015")) {
			System.out.println(text2);

		}

	}



	public static void main(String[] args) {


		U1002 a = new U1002();
		a.t1003();
		a.t1004();
		a.t1005();
		a.t1006();

	}
}
