package WebElements;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class WorkingWithgetText {
	public static void main(String[] args) {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://www.flipkart.com");
//search iphone

		driver.findElement(By.name("q")).sendKeys("iphone", Keys.ENTER);

		String productPrice = "//div[text()='Apple iPhone 16 (Black, 128 GB)']";

		String productName = "//div[text()='Apple iPhone 16 (Black, 128 GB)']";

		driver.findElement(By.xpath(
				"//div[text()='Apple iPhone 16 (Black, 128 GB)']/ancestor::div[@class='ZFwe0M row']/descendant::div[@class='hZ3P6w DeU9vF']"));
		WebElement name = driver.findElement(By.xpath(productName));
		WebElement price = driver.findElement(By.xpath(productPrice));

		System.out.println(name.getText() + "==============" + price.getText());
	}
}
