package Popups;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Prompts {
	public static void main(String[] args) throws InterruptedException {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		driver.get("https://demoapps.qspiders.com/ui/alert/prompt?sublist=1");

		driver.findElement(By.xpath("//td[text()='Levis Shirt']/ancestor::tr//input[@type='checkbox']")).click();
		driver.findElement(By.id("deleteButton")).click();
		
		Thread.sleep(3000);
		System.out.println(driver.switchTo().alert().getText());
		driver.switchTo().alert().sendKeys("i don't like this product");
		Thread.sleep(3000);
		
		driver.switchTo().alert().accept();

	}
}
