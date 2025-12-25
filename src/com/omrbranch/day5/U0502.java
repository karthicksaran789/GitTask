package com.omrbranch.day5;

import org.jspecify.annotations.Nullable;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

import zmq.io.net.tcp.TcpAddress;

public class U0502 {

	public static void main(String[] args) {
		WebDriver driver = new ChromeDriver();
		driver.get("https://www.omrbranch.com/apitestingtraininginchennaiomr");
		
		String expValue="Karthick";
		WebElement txtFname = driver.findElement(By.id("first_name"));
		txtFname.sendKeys(expValue);
		
		String actValue = txtFname.getDomProperty("value");
		System.out.println(actValue);
		
		//-----------------------------------------------------------------------------------
		
		String expValue1="Saran";
		WebElement txtLname = driver.findElement(By.id("last_name"));
		txtLname.sendKeys(expValue1);
		
		String actValue1 = txtLname.getDomProperty("value");
		System.out.println(actValue1);
	
		//-----------------------------------------------------------------------------------
		
		
		String expvalue2 = "155/48,kambar st.,near thirunagar, salem-8.";
		WebElement txtADD = driver.findElement(By.xpath("//textarea[@cols='50']"));
		txtADD.sendKeys(expvalue2);
		
		String actvalue2 = txtADD.getDomProperty("value");
		System.out.println(actvalue2);
		
		//-----------------------------------------------------------------------------------
		
		String expvalue3 = "ks@12345.gmail.com";
		WebElement txtEmail = driver.findElement(By.id("email"));
		txtEmail.sendKeys(expvalue3);
			
		String actvalue3 = txtEmail.getDomProperty("value");
		System.out.println(actvalue3);
		
		//-----------------------------------------------------------------------------------
		
		String expvalue4 = "9092335820";
		WebElement txtPhone = driver.findElement(By.id("phone"));
		txtPhone.sendKeys(expvalue4);
		
		String actvalue4 = txtPhone.getDomProperty("value");
		System.out.println(actvalue4);
		
		//-----------------------------------------------------------------------------------

		WebElement rdoGender = driver.findElement(By.id("male"));
		rdoGender.click();
		
		boolean selected = rdoGender.isSelected();
		System.out.println(selected);
		
		//-----------------------------------------------------------------------------------

		String expvalue5 = "ks@12345";
		WebElement txtPass = driver.findElement(By.id("password"));
		txtPass.sendKeys(expvalue5);
		
		String actvalue5 = txtPass.getDomProperty("value");
		System.out.println(actvalue5);
		
		//-----------------------------------------------------------------------------------

		String expvalue6 = "ks@12345";
		WebElement txtcon = driver.findElement(By.id("confirm-password"));
		txtcon.sendKeys(expvalue6);
		
		String actvalue6 = txtcon.getDomProperty("value");
		System.out.println(expvalue6);
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
			}

}
