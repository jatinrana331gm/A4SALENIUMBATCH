package Framess;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class WorkingWithFrames {
	public static void main(String[] args) {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		driver.get("https://omayo.blogspot.com/");
		// use //iframe
//	1st way
		driver.switchTo().frame(0);

//	2nd way
		driver.switchTo().frame("navbar-iframe");

//	3rd way
		driver.switchTo().frame(driver.findElement(By.xpath("//iframe[contains (@src,'https://www.blogger')]")));

		driver.findElement(By.xpath("//input[@class='ENqPLc']")).sendKeys("dvrgythyr");

//		 
	}
}
