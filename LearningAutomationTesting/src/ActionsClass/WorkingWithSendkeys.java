package ActionsClass;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class WorkingWithSendkeys {
	public static void main(String[] args) {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://www.flipkart.com");

		Actions a = new Actions(driver);
		a.sendKeys(driver.findElement(By.name("q")), " iphone").perform();
		a.click(driver.findElement(By.xpath("//button[@aria-label='Search for Products, Brands and More']"))).perform();
	}
}
