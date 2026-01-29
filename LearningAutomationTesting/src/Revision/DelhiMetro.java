package Revision;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class DelhiMetro {
	public static void main(String[] args) throws InterruptedException {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();

		driver.get("https://delhimetrorail.com/");
		driver.findElement(By.cssSelector("[id='buttonDismiss1'][class='btn-close ']")).click();
		
		Thread.sleep(2000);
		driver.findElement(By.cssSelector("[class='form-select filter-button'][id='FromStation']")).click();
//				.sendKeys("ROHINI SECTOR - 18, 19");

	}
}
