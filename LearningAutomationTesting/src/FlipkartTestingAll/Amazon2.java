package FlipkartTestingAll;

import java.time.Duration;
import java.util.List;
import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Amazon2 {
	public static void main(String[] args) {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.get("https://www.amazon.in/");
		driver.findElement(By.id("twotabsearchtextbox")).sendKeys("laptops", Keys.ENTER);

		String laptopClassNamesAll = ".//a[@class='a-link-normal s-line-clamp-2 s-line-clamp-3-for-col-12 s-link-style a-text-normal']";
		List<WebElement> laptops = driver.findElements(By.xpath(laptopClassNamesAll));

		for (WebElement laptop : laptops) {
			String name = laptop.getText();

			// Relative XPath: current laptop ke parent block me price
			String price = laptop
					.findElement(By.xpath(
							".//ancestor::div[@class='puisg-col-inner']/descendant::span[@class='a-price-whole']"))
					.getText();

			System.out.println(name + "====>" + price);
		}

		driver.quit();
	}
}
