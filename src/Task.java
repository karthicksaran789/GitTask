import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;

public class Task {

	public static void main(String[] args) {
WebDriver driver = new FirefoxDriver();
WebDriver d = new EdgeDriver();

Alert alert = driver.switchTo().alert();
alert.accept();
alert.dismiss();

WebElement element = driver.findElement(By.id("id"));
element.getText();








	}

}
