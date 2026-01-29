package JavascriptExector;

import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Zomato {
public static void main(String[] args) throws InterruptedException {
	WebDriver driver = new ChromeDriver();
	driver.manage().window().maximize();
	driver.get("https://www.zomato.com");
	
	JavascriptExecutor j = (JavascriptExecutor) driver;
	for(int i=0;i<3;i++) {
		j.executeScript("window.scrollBy(0,1000)");
		Thread.sleep(1000);
	}
	
	for(int i=0;i<3;i++) {
		j.executeScript("window.scrollBy(0,-1000)");
		Thread.sleep(1000);
	}
}
} 
