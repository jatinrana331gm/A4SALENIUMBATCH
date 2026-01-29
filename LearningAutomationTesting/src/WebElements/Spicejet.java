package WebElements;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Spicejet {
	public static void main(String[] args) throws InterruptedException {

		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://www.spicejet.com");

		Thread.sleep(2000);

		WebElement toTo = driver.findElement(By.xpath("//input[@value='Select Destination']"));
		toTo.click();

		Thread.sleep(200);

		toTo.sendKeys("Patna");

		Thread.sleep(2000);

		WebElement Patna = driver.findElement(By.xpath("//div[text()='Jay Prakash Narayan International Airport']"));
		Patna.click();

		Thread.sleep(3000);

		WebElement date = driver.findElement(By.xpath(
				"//div[@class='css-1dbjc4n r-1awozwy r-19m6qjp r-156aje7 r-y47klf r-1phboty r-1d6rzhh r-1pi2tsx r-1777fci r-13qz1uu']"));
		date.click();

		Thread.sleep(2000);

		WebElement search = driver.findElement(By.xpath("//div[@data-testid='home-page-flight-cta']"));
		search.click();

		Thread.sleep(3000);

		List<WebElement> dates = driver.findElements(By.xpath(
				"//div[@class='css-76zvg2 r-1862ga2 r-1enofrn']/ancestor::div[@data-testid='lowfare-calendar-dateId']"));
		List<WebElement> prices = driver.findElements(By.xpath(
				"//div[@class='css-76zvg2 r-homxoj r-1i10wst r-1kfrs79']/parent::div[@class='css-1dbjc4n r-1awozwy r-18u37iz']"));

		System.out.println("no of dates checked: " + dates.size());
		System.out.println("no of prices checked: " + prices.size());

		Thread.sleep(2000);

		for (int i = 0; i < prices.size(); i++) {
			String d = dates.get(i).getText();
			String p = prices.get(i).getText();
			System.out.println("date :" + d + "---->" + "price :" + p);

		}

		Thread.sleep(5000);
		driver.quit();

	}

}

