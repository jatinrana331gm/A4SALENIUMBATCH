package Revision2;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class ClickAndSendkeys {
	public static void main(String[] args) throws InterruptedException {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://www.flipkart.com/");

		Thread.sleep(3000);
		Actions a = new Actions(driver);
		WebElement searchtf = driver.findElement(By.name("q"));
		WebElement searchclickbt = driver
				.findElement(By.xpath("//button[@aria-label='Search for Products, Brands and More']"));
		a.sendKeys(searchtf, "iphone").perform();
		Thread.sleep(3000);
		a.click(searchclickbt).perform();
		Thread.sleep(3000);
		driver.quit();

	}
}
