package Xpath;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class AssignmentMakeMyTrip {
	public static void main(String[] args) throws InterruptedException {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		driver.get("https://www.makemytrip.com/");
//		Thread.sleep(4000);

		driver.findElement(By.xpath(
				"//img[contains(@src,'https://jsak.mmtcdn.com/pwa/platform-myra-ui/static/sub_icons/close-icon.png')]"))
				.click();
//		Thread.sleep(3000);
		driver.findElement(By.xpath("//span[contains (@class,'commonModal__close')]")).click();

//		Thread.sleep(2000);
		driver.findElement(By.xpath("//span[contains(@class,'chNavIcon appendBottom2 chSprite chTrain')]")).click();

//		Thread.sleep(2000);
		driver.findElement(By.xpath("//input[contains(@id,'fromCity')]")).click();

//		Thread.sleep(2000);

		driver.findElement(By.xpath("//span[contains(text(),'Mumbai')]")).click();
//		Thread.sleep(2000);

		driver.findElement(By.xpath("//span[contains(text(),'New Delhi Railway Station')]")).click();
//		Thread.sleep(2000);

		driver.findElement(By.xpath("//input[contains(@id,'travelDate')]")).click();
//		Thread.sleep(2000);
		driver.findElement(By.xpath("//div[contains(@aria-label,'Wed Jan 21 2026')]")).click();
//		Thread.sleep(2000);

		driver.findElement(By.xpath("//span[contains(text(),'Class')]")).click();
//		Thread.sleep(2000);

		driver.findElement(By.xpath("//li[contains(text(),'First AC')]")).click();
//		Thread.sleep(2000);

		driver.findElement(By.xpath("//a[text()='Search']")).click();
		
		

	}
}
