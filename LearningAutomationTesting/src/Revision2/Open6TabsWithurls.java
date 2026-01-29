package Revision2;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WindowType;
import org.openqa.selenium.chrome.ChromeDriver;

public class Open6TabsWithurls {
	public static void main(String[] args) {

		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		
		String[] urls = {
				"https://www.facebook.com",
				"https://www.google.com",
				"https://www.youtube.com",
				"https://www.amazon.in",
				"https://www.flipkart.com",
				"https://www.instagram.com"
		};

		for (int i = 0; i < urls.length; i++) {

			if (i == 0) {

				driver.get(urls[i]);
			} else {

				driver.switchTo().newWindow(WindowType.TAB);
				driver.get(urls[i]);
			}
		}
	}
}
