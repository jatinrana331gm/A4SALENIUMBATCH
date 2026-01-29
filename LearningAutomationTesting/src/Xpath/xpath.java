package Xpath;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class xpath {
	public static void main(String[] args) throws InterruptedException {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		Thread.sleep(2000);
		driver.get("https://www.nseindia.com/");

		Thread.sleep(2000);
		driver.findElement(By.xpath(
				"//div[@class='slick-slide slick-active slick-current']/following-sibling::div[@class='slick-slide slick-cloned']/descendant::p[text()='NIFTY 50']/following-sibling::p[text()='-193.55']"))
				.click();

		driver.findElement(By.xpath(
				"//div[@class='slick-slide']/preceding-sibling::div[@class='slick-slide slick-active slick-current']/descendant::p[text()='NIFTY NEXT 50']"))
				.click();  // preceding
	}
}
