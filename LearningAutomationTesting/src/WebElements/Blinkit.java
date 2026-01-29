package WebElements;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Blinkit {
	public static void main(String[] args) throws InterruptedException {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://blinkit.com/");

		driver.findElement(By.xpath("//button[text()='Detect my location']")).click();
		Thread.sleep(6000);

		WebElement search = driver
				.findElement(By.xpath("//div[@class='SearchBar__AnimationWrapper-sc-16lps2d-1 iJnYYS']"));
		search.click();
		Thread.sleep(3000);

		driver.findElement(By.xpath("//input[@class='SearchBarContainer__Input-sc-hl8pft-3 irVxjq']"))
				.sendKeys("vegetables");
		Thread.sleep(2000);

		String productName = "//div[@class='tw-text-300 tw-font-semibold tw-line-clamp-2']";
		List<WebElement> vegetables = driver.findElements(By.xpath(productName));
		for (WebElement veg : vegetables) {
			String name = veg.getText();
			String pricexpath = "//div[text()='Yu Korean Ramen Noodles - Cheesy Veg Carbonara']/ancestor::div[@class='tw-flex tw-w-full tw-flex-col']/descendant::div[@class='tw-text-200 tw-font-semibold']";

//	String pricexpath = "//div[text () ='"+name+"']/../../..//div[@class='tw-text-200 tw-font-semibold']";
			String price = driver.findElement(By.xpath(pricexpath)).getText();
			System.out.println(name + "====>" + price);
		}

	}
}

