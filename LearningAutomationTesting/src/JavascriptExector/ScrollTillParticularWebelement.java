package JavascriptExector;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.Point;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class ScrollTillParticularWebelement {
	public static void main(String[] args) throws InterruptedException {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://www.zomato.com");

		WebElement scrollTill = driver.findElement(By.xpath("(//div[text()='What’s waiting for you '])[2]"));

		Point p = scrollTill.getLocation();
		int x = p.getX();
		int y = p.getY();

		Thread.sleep(1000);
		JavascriptExecutor j = (JavascriptExecutor) driver;
		j.executeScript("window.scrollBy(" + x + "," + y + ")");

		// OR

//		j.executeScript("arguments[0].scrollIntoView(true)", scrollTill);
	}
}
