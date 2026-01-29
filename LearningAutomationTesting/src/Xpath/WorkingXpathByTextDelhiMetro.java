package Xpath;

import java.io.File;
import java.io.IOException;
import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.io.FileHandler;

public class WorkingXpathByTextDelhiMetro {
	public static void main(String[] args) throws IOException {

		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();

		// Implicit wait only
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.manage().timeouts().pageLoadTimeout(Duration.ofSeconds(25));



		driver.get("https://delhimetrorail.com/");

		WebElement cross = driver.findElement(By.xpath("(//button[@id='buttonDismiss1'])[1]"));
		cross.click();

		WebElement from = driver.findElement(By.xpath("//input[@id='FromStation']"));
		from.click();

		WebElement line3 = driver.findElement(By.xpath("//div[text()='Line 3']"));
		line3.click();

		WebElement station = driver.findElement(By.xpath("//font[text()='DWARKA SECTOR - 11']"));
		station.click();

		WebElement To = driver.findElement(By.xpath("//input[@id='ToStation']"));
		To.click();

		WebElement line2 = driver.findElement(By.xpath("//div[text()='Line 2']"));
		line2.click();

		WebElement station2 = driver.findElement(By.xpath("//font[text()='ROHINI SECTOR - 18, 19']"));
		station2.click();

		WebElement ShowRoute = driver.findElement(By.xpath("//button[text()='Show Route & Fare']"));
		ShowRoute.click();

		// screenshot
		TakesScreenshot t = (TakesScreenshot) driver;
		File src = t.getScreenshotAs(OutputType.FILE);
		File dest = new File("./Screenshots/RouteMetros.png");
		FileHandler.copy(src, dest);

		driver.quit();
	}
}
