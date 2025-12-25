package com.omrbranch.day2;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.edge.EdgeDriver;

public class U0202 {

	public static void main(String[] args) {
		WebDriver driver = new EdgeDriver();
		driver.manage().window().maximize();

		driver.get("https://www.omrbranch.com/apitestingtraininginchennaiomr");
		driver.findElement(By.id("first_name")).sendKeys("karthi@gmail.com");

		WebElement txtLastName = driver.findElement(By.id("last_name"));
		txtLastName.sendKeys("OMR");

		WebElement txtPhone = driver.findElement(By.id("phone"));
		txtPhone.sendKeys("9944152058");

		WebElement txtEmail = driver.findElement(By.id("email"));
		txtEmail.sendKeys("greenstechchennaiomr@gmail.com");

		WebElement txtAddress = driver.findElement(By.xpath("//textarea[@cols='50']"));
		txtAddress.sendKeys("ICICI Bank Upstairs, Balamurugan Garden, Plot No.19, Landmark:opposite to SangeethaHotel,"
				+ "Okkiam, Chennai, TamilNadu 600097");

		WebElement txtPassword = driver.findElement(By.id("password"));
		txtPassword.sendKeys("Greens@123");

		WebElement txtPassword1 = driver.findElement(By.id("confirm-password"));
		txtPassword1.sendKeys("Greens@123");





	}

}
