package com.omrbranch.day5;

import org.bouncycastle.jcajce.provider.digest.Blake2b.Blake2b256;
import org.jspecify.annotations.Nullable;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class U0503 {

	public static void main(String[] args) {

		WebDriver driver = new ChromeDriver();
		driver.get("https://www.omrbranch.com/apitestingtraininginchennaiomr");
		
		WebElement rdoGender = driver.findElement(By.id("male"));
		rdoGender.click();
		
		String actvalue = rdoGender.getDomProperty("value");
		System.out.println(actvalue);
		
		boolean displayed = rdoGender.isDisplayed();
		System.out.println(displayed);
		
		boolean enabled = rdoGender.isEnabled();
		System.out.println(enabled);
		
		boolean selected = rdoGender.isSelected();
		System.out.println(selected);
		
//===================================================================================================

		
		WebElement btnC1 = driver.findElement(By.id("checkbox-cricket"));
		btnC1.click();
		
		WebElement btnC2 = driver.findElement(By.id("checkbox-movie"));
		btnC2.click();
		
		WebElement btnC3 = driver.findElement(By.id("checkbox-hockey"));
		btnC3.click();
		
		String domProperty = btnC2.getDomProperty("value");
		System.out.println(domProperty);
		
		boolean displayed2 = btnC1.isDisplayed();
		System.out.println(displayed2);
		
		boolean enabled2 = btnC2.isEnabled();
		System.out.println(enabled2);
		
		boolean selected2 = btnC3.isSelected();
		System.out.println(selected2);
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
	}

}
