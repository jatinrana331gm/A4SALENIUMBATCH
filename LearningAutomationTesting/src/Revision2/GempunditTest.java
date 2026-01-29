package Revision2;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class GempunditTest {
	public static void main(String[] args) {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.get("https://www.gempundit.com/");

		Actions a = new Actions(driver);
		a.moveToElement(driver.findElement(By.xpath("//a[@title='Jewellery']"))).perform();

		driver.findElement(By.xpath("//a[@href='https://www.gempundit.com/collections/rakhi']")).click();

		driver.switchTo().window("https://www.gempundit.com/");
		driver.quit();
	}
}
