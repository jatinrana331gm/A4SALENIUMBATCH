package webDriverMethods;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebDriver.Options;
import org.openqa.selenium.WebDriver.Window;
import org.openqa.selenium.chrome.ChromeDriver;

public class WorkingWithOptions {
public static void main(String[] args) {
	
	WebDriver driver = new ChromeDriver();
	
 	Options m = driver.manage();
 	Window w = m.window();
 	w.maximize();
//	  optimized code :
	driver.manage().window().maximize();
	
	
	driver.get("https: www.flipkart.com");
	
	String actualUrl = driver.getCurrentUrl();
	String expectedUrl = "htttps: www.flipkart.com";
	
	if(actualUrl.equals(expectedUrl))
		System.out.println("login page displayed successfully");
	
	else
		System.out.println("login page is not displayed");
	
	String sourceCode = driver.getPageSource();
	System.out.println(sourceCode);
}
}
