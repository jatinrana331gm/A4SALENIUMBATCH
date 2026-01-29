package Popups;

import java.time.Duration;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class AlertPopup {
	public static void main(String[] args) throws InterruptedException {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		driver.get("https://omayo.blogspot.com/");

		Thread.sleep(2000);
		WebElement dbclick = driver.findElement(By.xpath("//button[@ondblclick='dblclickAlert()']"));
		Actions a = new Actions(driver);
		a.doubleClick(dbclick).perform();

		Alert b = driver.switchTo().alert();
		b.accept();
	}
}
