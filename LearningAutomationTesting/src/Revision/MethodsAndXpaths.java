package Revision;

import org.openqa.selenium.By;
import org.openqa.selenium.Rectangle;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class MethodsAndXpaths {
	public static void main(String[] args) throws InterruptedException {

		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://demowebshop.tricentis.com/");
		Thread.sleep(2000);

//		String BooksCategory = "//div[@class='listbox']/ancestor::div[@class='block block-category-navigation']//a[normalize-space()='Books']";
//		driver.findElement(By.xpath(BooksCategory)).click();
//
//		Thread.sleep(3000);
		String Gift = "//a[text()='$25 Virtual Gift Card']";
		String Price = "//a[text()='$25 Virtual Gift Card']/ancestor::div[@class='product-item']//span[@class='price actual-price']";

		String virtualGiftCart = "//a[text()='$25 Virtual Gift Card']/ancestor::div[@class='product-item']/descendant::input[@value='Add to cart']";
		WebElement productDetails = driver.findElement(By.xpath(virtualGiftCart));
		productDetails.click();

		WebElement Gifts = driver.findElement(By.xpath(Gift));
		WebElement Prices = driver.findElement(By.xpath(Price));

		System.out.println(Gifts.getText() + "=======" + Prices.getText());
		Thread.sleep(3000);

		driver.navigate().back();
		Thread.sleep(3000);
		WebElement laptop14 = driver.findElement(By.xpath(
				"//a[text()='14.1-inch Laptop']/ancestor::div[@class='product-item']/descendant::input[@value='Add to cart']"));

		// tagName finds , csssVlue finds
		System.out.println(laptop14.getTagName());

		System.out.println(laptop14.getCssValue("font-size"));
		System.out.println(laptop14.getCssValue("color"));
		System.out.println(laptop14.getCssValue("font-family"));

		// mixed rectangles + axis
		Thread.sleep(3000);
//		driver.navigate().back();
		Thread.sleep(3000);
		Rectangle Rectangles = driver.findElement(By.xpath(
				"//a[text()='14.1-inch Laptop']/ancestor::div[@class='product-item']/descendant::input[@value='Add to cart']"))
				.getRect();

		int height = Rectangles.height;
		int width = Rectangles.width;
		int x = Rectangles.getX();
		int y = Rectangles.getY();

		System.out.println("Height is :" + " " + height + " ," + "width is : " + " " + width + ", " + "x axis is : "
				+ " " + x + " ," + "y axis is: " + " " + y);

		driver.quit();
	}
}
