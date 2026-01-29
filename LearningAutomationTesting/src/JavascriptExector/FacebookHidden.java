package JavascriptExector;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class FacebookHidden {
	public static void main(String[] args) throws InterruptedException {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://www.facebook.com/r.php?entry_point=login");

		Thread.sleep(3000);

		driver.findElement(By.xpath("//label[text()='Custom']")).click();
		JavascriptExecutor j = (JavascriptExecutor) driver;
		j.executeScript("arguments[0].value='male'", driver.findElement(By.id("custom_gender")));
	}
}
