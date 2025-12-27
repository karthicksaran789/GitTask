package com.omrbranch.day1;


import org.openqa.selenium.WebDriver;
import org.openqa.selenium.edge.EdgeDriver;




public class Day1_U0101 {

	public void t0101_LaunchOmrBranch() {
		
		WebDriver driver = new EdgeDriver();
		driver.get("https://www.omrbranch.com/");
		
	
		String appTitle = driver.getTitle();
		System.out.println(appTitle);
		
		
		String appUrl = driver.getCurrentUrl();
		System.out.println(appUrl);
		
		driver.quit();
		
	}
	public void t0102_TraininginOmr() {
		
		WebDriver driver = new EdgeDriver();
		driver.get("https://traininginomr.co.in/");
		
		
		String appTitle = driver.getTitle();
		System.out.println(appTitle);
		
		
		String appUrl = driver.getCurrentUrl();
		System.out.println(appUrl);
		
		driver.quit();
}
	public void t0103_GreensTech() {
	
	WebDriver driver = new EdgeDriver();
	driver.get("https://greenstech.in/");
	

	String t1 = driver.getTitle();
	System.out.println(t1);
	
	
	String t2 = driver.getCurrentUrl();
	System.out.println(t2);
	
	driver.quit();
}
	public static void main(String[] args) {
		
		Day1_U0101 day1 = new Day1_U0101();
		day1.t0101_LaunchOmrBranch();
		day1.t0102_TraininginOmr();
		day1.t0103_GreensTech();
		
		System.out.println("integer");
		System.out.println("character");
		System.out.println("float");
		System.out.println("boolean");
		System.out.println("string");
		System.out.println("double");
		System.out.println("integer");
		System.out.println("character");
		System.out.println("float");
		System.out.println("boolean");
		System.out.println("string");
		System.out.println("double");
		System.out.println("integer");
		System.out.println("character");
		System.out.println("float");
		System.out.println("boolean");
		System.out.println("string");
		System.out.println("double");
	}

}
