import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Pratice {

	public static void main(String[] args) throws InterruptedException {
		WebDriver driver = new ChromeDriver();
		try{
			driver.get("https://www.redbus.com/");
			driver.manage().window().maximize();
	
			JavascriptExecutor js = (JavascriptExecutor) driver;
			
			Thread.sleep(2000);
			
//			driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
//			
//			WebElement close = driver.findElement(By.xpath("//span[@class='commonModal__close']"));
//			js.executeScript("arguments[0].click()", close);
//			
//			WebElement search = driver.findElement(By.xpath("//a[contains(text(),'Search')]"));
//			js.executeScript("arguments[0].click()", search);
//			
//			WebElement airLines = driver.findElement(By.xpath("//p[contains(text(),'Airlines')]"));
//			js.executeScript("arguments[0].scrollIntoView(true)", airLines);
//	
//			Thread.sleep(2000);
//			
//			WebElement txt1 = driver.findElement(By.xpath("//p[contains(text(),' Air India   ')]"));
//			System.out.println(txt1.getText());
//			
//			WebElement txt2 = driver.findElement(By.xpath("//p[contains(text(),' Air India Express   ')]"));
//			System.out.println(txt2.getText());
//			
//			WebElement txt3 = driver.findElement(By.xpath("//p[contains(text(),' Akasa Air   ')]"));
//			System.out.println(txt3.getText());
//			
//			WebElement txt4 = driver.findElement(By.xpath("//p[contains(text(),' IndiGo   ')]"));
//			System.out.println(txt4.getText());
//			
//			WebElement txt5 = driver.findElement(By.xpath("//p[contains(text(),' SpiceJet   ')]"));
//			System.out.println(txt5.getText());
		}
		catch (Exception e) {
			System.out.println("Exception: " + e);
		}
		
		finally {
			driver.quit();
		}
		
		
	}

}
