package Revision;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class NavigationRefresh {
	public static void main(String[] args) throws InterruptedException {

		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();

		driver.get("file:///C:/Users/jatin/Downloads/selenium-practice.html");
		Thread.sleep(2000);

		driver.findElement(By.id("username")).sendKeys("Jatin");
		driver.findElement(By.id("password")).sendKeys("12345");

		driver.findElement(By.id("male")).click();

		driver.findElement(By.id("terms")).click();

		driver.findElement(By.id("uploadFile"))
				.sendKeys("C:\\Users\\jatin\\Downloads\\pexels-john-callery-3749962-5714419.jpg");

		driver.findElement(By.id("loginBtn")).click();
		Thread.sleep(2000);

		driver.switchTo().alert().accept();

		driver.findElement(By.id("googleLink")).click();

		// Navigation
		driver.navigate().back();
		driver.navigate().refresh();
		driver.quit();
	}
}
