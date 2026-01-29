package RelativeAboveLocator;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.locators.RelativeLocator;

public class RightOff {
	public static void main(String[] args) {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		driver.get("https://demowebshop.tricentis.com/");

		WebElement cart = driver.findElement(By.xpath("//span[text()='Shopping cart']"));
		WebElement login = driver.findElement(RelativeLocator.with(By.xpath("//span[text()='Wishlist']")).toRightOf(cart));
		login.click();

	}
}
