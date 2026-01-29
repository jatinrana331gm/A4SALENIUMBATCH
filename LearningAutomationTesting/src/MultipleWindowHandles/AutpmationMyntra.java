package MultipleWindowHandles;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class AutpmationMyntra {
public static void main(String[] args) throws InterruptedException {
	WebDriver driver = new ChromeDriver();
	driver.manage().window().maximize();
	driver.get("https://www.myntra.com");
	
	Thread.sleep(3000);
	
	driver.findElement(By.xpath("//input[@placeholder='Search for products, brands and more']")).sendKeys("shoes",Keys.ENTER);
	Thread.sleep(3000);
	
	driver.findElement(By.xpath("))
}
}
