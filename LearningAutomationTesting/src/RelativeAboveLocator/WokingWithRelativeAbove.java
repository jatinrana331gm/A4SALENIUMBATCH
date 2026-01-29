package RelativeAboveLocator;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.locators.RelativeLocator;

public class WokingWithRelativeAbove {
	public static void main(String[] args) {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		driver.get("https://www.facebook.com");

//		WebElement cna = driver.findElement(By.xpath("//a[text()='Create new account']"));
//
//		WebElement forgotpassword = driver.findElement(RelativeLocator.with(By.tagName("a")).above(cna));
//		forgotpassword.click();

		WebElement forgotpasswords = driver.findElement(By.linkText("Forgotten password?"));

		driver.findElement(RelativeLocator.with(By.tagName("a")).below(forgotpasswords)).click();

	}
}
