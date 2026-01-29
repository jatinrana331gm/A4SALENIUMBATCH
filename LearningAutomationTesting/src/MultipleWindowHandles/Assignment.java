package MultipleWindowHandles;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.WindowType;
import org.openqa.selenium.chrome.ChromeDriver;

public class Assignment {
	public static void main(String[] args) throws InterruptedException {

		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();

		// ================= WEBSITE 1 =================
		driver.get("https://www.district.in/");
		Thread.sleep(3000);

		driver.findElement(By.xpath("(//img[@alt='Border 2'])[1]")).click();
		Thread.sleep(3000);

		JavascriptExecutor js = (JavascriptExecutor) driver;
		js.executeScript("window.scrollBy(0,1500)");
		Thread.sleep(2000);

		driver.findElement(By.xpath(
				"(//div[text()='09:15 AM']/ancestor::li[contains(@class,'timeblock')]//span[text()='LASER'])[1]"))
				.click();

		Thread.sleep(3000);
		js.executeScript("window.scrollBy(0,1500)");
		Thread.sleep(2000);

		// Seat selection
		List<WebElement> seats = driver.findElements(
				By.xpath("//span[contains(@aria-label,'row F') and contains(@class,'available')]"));

		System.out.println("Available seats in Row F: " + seats.size());

		int seatsToBook = Math.min(10, seats.size());

		for (int i = 0; i < seatsToBook; i++) {
			seats.get(i).click();
			Thread.sleep(500);
		}

		driver.findElement(By.xpath("//button[@aria-label='Proceed']")).click();
		Thread.sleep(4000);

		// ================= WEBSITE 2 =================
		driver.switchTo().newWindow(WindowType.TAB);
		driver.get("https://in.bookmyshow.com/");
		Thread.sleep(5000);

		driver.findElement(By.xpath("//span[text()='Detect my location']")).click();
		Thread.sleep(3000);

	}
}
