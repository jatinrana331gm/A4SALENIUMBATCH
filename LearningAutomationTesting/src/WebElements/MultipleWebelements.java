package WebElements;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class MultipleWebelements {
	public static void main(String[] args) throws InterruptedException {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://www.makemytrip.com/");
		Thread.sleep(2000);
	
		driver.findElement(By.xpath("//img[@alt='minimize']")).click();

		Thread.sleep(2000);
		driver.findElement(By.xpath("//img[contains(@src,'close-icon')]")).click();

	}
}

