package MultipleWindowHandles;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.WindowType;
import org.openqa.selenium.chrome.ChromeDriver;

public class AssignmentBookingBorder2 {
	public static void main(String[] args) throws InterruptedException {

		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://www.district.in/");

		Thread.sleep(2000);
		driver.findElement(By.xpath("(//img[@alt='Border 2'])[1]")).click();

		Thread.sleep(2000);
		driver.findElement(By.xpath("//div[@aria-label='Wednesday28']")).click();
		Thread.sleep(4000);

		driver.findElement(By.xpath(
				"(//div[text()='10:15 AM']/ancestor::li[contains(@class,'timeblock')]//span[text()='RECLINERS'])[1]"))
				.click();

		Thread.sleep(3000);

		// ✅ Fetch all available seats from Row F
		List<WebElement> seats = driver
				.findElements(By.xpath("//span[contains(@aria-label,'row F') and contains(@class,'available')]"));

		System.out.println("Total available seats in Row F: " + seats.size());

		// ✅ Select first 10 seats
		for (int i = 0; i < 10; i++) {
			seats.get(i).click();
			Thread.sleep(500);
		}

		// Proceed click
		driver.findElement(By.xpath("//button[@aria-label='Proceed']")).click();

		// move to new tab bookmyshow
		Thread.sleep(5000);
		driver.switchTo().newWindow(WindowType.TAB);
		driver.get("https://in.bookmyshow.com/");

		Thread.sleep(8000);
//		driver.findElement(By.xpath("//span[text()='Detect my location']")).click();
		driver.findElement(By.xpath("//input[@placeholder='Search for your city']")).sendKeys("gurugram",
				Keys.TAB.ENTER);
		Thread.sleep(3000);
		driver.findElement(By.xpath("//span[text()='Gurugram']")).click();
		Thread.sleep(7000);

		// border click
		driver.findElement(By.xpath("//div[text()='Border 2']")).click();
		Thread.sleep(8000);

		// click on book tickets
		driver.findElement(By.xpath("(//span[text()='Book tickets'])[1]")).click();
		Thread.sleep(7000);

		//problem blocked started here-----======
		driver.findElement(By.xpath("//span[text()='4DX']")).click();
		Thread.sleep(7000);

		driver.findElement(By.xpath("//div[text()='11:20 PM']")).click();
		Thread.sleep(6000);
		driver.findElement(By.xpath("//li[@id='quantity-10']")).click();
		Thread.sleep(7000);

		driver.findElement(By.xpath("//div[text()='Select Seats']")).click();
		Thread.sleep(4000);

	}
}
