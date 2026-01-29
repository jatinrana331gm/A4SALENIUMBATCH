package webDriverMethods;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class WorkingWithGetCurrentUrl {
public static void main(String[] args) {
	
	WebDriver driver = new ChromeDriver();
	driver.get("https: www.flipkart.com");
	
	String actualUrl = driver.getCurrentUrl();
	String expectedUrl = "htttps: www.flipkart.com";
	
	if(actualUrl.equals(expectedUrl))
		System.out.println("login page displayed successfully");
	
	else
		System.out.println("login page is not displayed");
}
}
