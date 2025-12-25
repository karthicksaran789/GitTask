package com.omrbranch.day8;

import java.awt.AWTException;
import java.awt.Robot;
import java.awt.event.KeyEvent;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class U0805 {

	public static void main(String[] args) throws AWTException {

		WebDriver driver = new ChromeDriver();
		driver.get("https://www.google.com/?zx=1761214591283&no_sw_cr=1");
		driver.manage().window().maximize();
		
		
		        Robot robot = new Robot();

		        // Greens Technologys
		        robot.keyPress(KeyEvent.VK_SHIFT); robot.keyPress(KeyEvent.VK_G); robot.keyRelease(KeyEvent.VK_G); robot.keyRelease(KeyEvent.VK_SHIFT);
		        robot.keyPress(KeyEvent.VK_R); robot.keyRelease(KeyEvent.VK_R);
		        robot.keyPress(KeyEvent.VK_E); robot.keyRelease(KeyEvent.VK_E);
		        robot.keyPress(KeyEvent.VK_E); robot.keyRelease(KeyEvent.VK_E);
		        robot.keyPress(KeyEvent.VK_N); robot.keyRelease(KeyEvent.VK_N);
		        robot.keyPress(KeyEvent.VK_S); robot.keyRelease(KeyEvent.VK_S);
		        robot.keyPress(KeyEvent.VK_SPACE); robot.keyRelease(KeyEvent.VK_SPACE);

		        robot.keyPress(KeyEvent.VK_SHIFT); robot.keyPress(KeyEvent.VK_T); robot.keyRelease(KeyEvent.VK_T); robot.keyRelease(KeyEvent.VK_SHIFT);
		        robot.keyPress(KeyEvent.VK_E); robot.keyRelease(KeyEvent.VK_E);
		        robot.keyPress(KeyEvent.VK_C); robot.keyRelease(KeyEvent.VK_C);
		        robot.keyPress(KeyEvent.VK_H); robot.keyRelease(KeyEvent.VK_H);
		        robot.keyPress(KeyEvent.VK_N); robot.keyRelease(KeyEvent.VK_N);
		        robot.keyPress(KeyEvent.VK_O); robot.keyRelease(KeyEvent.VK_O);
		        robot.keyPress(KeyEvent.VK_L); robot.keyRelease(KeyEvent.VK_L);
		        robot.keyPress(KeyEvent.VK_O); robot.keyRelease(KeyEvent.VK_O);
		        robot.keyPress(KeyEvent.VK_G); robot.keyRelease(KeyEvent.VK_G);
		        robot.keyPress(KeyEvent.VK_Y); robot.keyRelease(KeyEvent.VK_Y);
		        robot.keyPress(KeyEvent.VK_S); robot.keyRelease(KeyEvent.VK_S);
		        robot.keyPress(KeyEvent.VK_ENTER); robot.keyRelease(KeyEvent.VK_ENTER);
		    }
		
		
		
		
		
		
		
		
		
	

}
