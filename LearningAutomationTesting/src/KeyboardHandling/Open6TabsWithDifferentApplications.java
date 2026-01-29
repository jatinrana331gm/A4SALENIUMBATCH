package KeyboardHandling;

import java.awt.AWTException;
import java.awt.Robot;
import java.awt.event.KeyEvent;
import java.util.ArrayList;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Open6TabsWithDifferentApplications {
	public static void main(String[] args) throws AWTException, InterruptedException {

		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();

		driver.get("https://www.google.com");

		Robot r = new Robot();

		for (int i = 1; i <= 5; i++) {
			r.keyPress(KeyEvent.VK_CONTROL);
			r.keyPress(KeyEvent.VK_T);

			r.keyRelease(KeyEvent.VK_T);
			r.keyRelease(KeyEvent.VK_CONTROL);

			Thread.sleep(1000);
		}

		ArrayList<String> tabs = new ArrayList<>(driver.getWindowHandles());

		driver.switchTo().window(tabs.get(0));
		driver.get("https://www.google.com");

		driver.switchTo().window(tabs.get(1));
		driver.get("https://www.youtube.com");

		driver.switchTo().window(tabs.get(2));
		driver.get("https://www.amazon.in");

		driver.switchTo().window(tabs.get(3));
		driver.get("https://www.flipkart.com");

		driver.switchTo().window(tabs.get(4));
		driver.get("https://www.myntra.com");

		driver.switchTo().window(tabs.get(5));
		driver.get("https://www.facebook.com");
	}
}