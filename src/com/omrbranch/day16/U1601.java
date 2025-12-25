package com.omrbranch.day16;
/*package com.omrbranch.day16;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import jdk.internal.org.objectweb.asm.tree.TryCatchBlockNode;



	public static void main(String[] args) {
		WebDriver driver = new ChromeDriver();	
		driver.manage().window().maximize();
		driver.get("https://www.omrbranch.com/");*/
		import org.openqa.selenium.By;
		import org.openqa.selenium.WebDriver;
		import org.openqa.selenium.WebElement;
		import org.openqa.selenium.chrome.ChromeDriver;
		import org.openqa.selenium.support.ui.ExpectedConditions;
		import org.openqa.selenium.support.ui.WebDriverWait;

		import java.time.Duration;

	//	public class SignUpAutomation {
			public class U1601 {
		    public static void main(String[] args) {
		        // Set path to your ChromeDriver
		        System.setProperty("webdriver.chrome.driver", "path/to/chromedriver");

		        WebDriver driver = new ChromeDriver();

		        // 1. Open browser and navigate to URL
		        driver.get("https://www.omrbranch.com");

		        // 2. Apply implicit wait
		        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));

		        // 3. Locate and click "Sign Up" button
		        driver.findElement(By.xpath("//a[text()='Sign Up']")).click();

		        // 4. Use explicit wait for form visibility
		        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
		        WebElement form = wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("registerForm")));

		        // 5. Fill in form fields (example fields)
		        driver.findElement(By.id("name")).sendKeys("Karthick");
		        driver.findElement(By.id("email")).sendKeys("karthick@example.com");
		        driver.findElement(By.id("password")).sendKeys("SecurePass123");

		        // 6. Wait for "Sign Up" button to be clickable
		        WebElement submitBtn = wait.until(ExpectedConditions.elementToBeClickable(By.id("signupBtn")));
		        submitBtn.click();

		        // 7. Print confirmation message
		        WebElement message = wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("confirmation")));
		        System.out.println("Confirmation Message: " + message.getText());

		        // Close browser
		        driver.quit();
		    }
		
	}


