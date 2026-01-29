package Revision;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class AmazonTesting {
public static void main(String[] args) {
	WebDriver driver = new ChromeDriver();
	driver.get("https: www.amazon.com");
	
	String s = driver.getCurrentUrl();
	System.out.println(s);
	
	String title = driver.getTitle();
	System.out.println(title);
	
 	String source = driver.getPageSource();
 	System.out.println(source);
	
	driver.manage().window().maximize();
	
 
 	driver.close();
}
}
