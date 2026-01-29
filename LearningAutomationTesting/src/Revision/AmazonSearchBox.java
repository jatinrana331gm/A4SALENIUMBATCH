package Revision;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class AmazonSearchBox {
	public static void main(String[] args) throws InterruptedException {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://www.amazon.in/");

		Thread.sleep(3000);
		WebElement searchbox = driver
				.findElement(By.xpath("//input[@type='text']/ancestor::form[@id='nav-search-bar-form']"));
		searchbox.click();

		Thread.sleep(2000);
		WebElement typess = driver.findElement(By.xpath("//input[@aria-label ='Search Amazon.in']"));
		typess.sendKeys("acer aspire 3 ryzen 7 7730u" + Keys.ENTER);

		Thread.sleep(2000);
		WebElement Ryzen7AddToCart = driver.findElement(By.xpath(
				"//span[text()='Aspire, AMD Ryzen 7-7730U, 16GB RAM, 512GB SSD, Full HD 15.6\"/39.62cm, Windows 11 Home, Pure Silver, 1.79KG, AS15-42, WiFi 6, AMD Graphics, Backlit Keyboard, 55Wh Battery Laptop']/ancestor::div[@class='a-section a-spacing-small a-spacing-top-small']/descendant::button[@aria-label='Add to cart']"));
		Ryzen7AddToCart.click();

		Thread.sleep(2000);

		WebElement cartitems = driver.findElement(By.xpath(
				"//span[@class='nav-cart-icon nav-sprite']/ancestor::a[@class='nav-a nav-a-2 nav-progressive-attribute']/descendant::span[normalize-space()='Cart']"));
		cartitems.click();

		Thread.sleep(2000);
		WebElement increment = driver
				.findElement(By.xpath("//div[@data-asin='B0DMFBW9X4']//button[@data-a-selector='increment']"));
		increment.click();

		Thread.sleep(2000);
		WebElement proceedtopy = driver.findElement(By.xpath("//input[@name='proceedToRetailCheckout']"));
		proceedtopy.click();

	}
}
