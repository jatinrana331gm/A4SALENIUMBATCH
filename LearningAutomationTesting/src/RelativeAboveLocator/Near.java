package RelativeAboveLocator;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.locators.RelativeLocator;

public class Near {
	public static void main(String[] args) {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		driver.get("https://demowebshop.tricentis.com/");

		WebElement cart = driver.findElement(By.xpath("//span[text()='Shopping cart']"));

		WebElement wishlist = driver.findElement(RelativeLocator.with(By.xpath("//a[text()='Wishlist']")).near(cart));

		wishlist.click();

	}
}
