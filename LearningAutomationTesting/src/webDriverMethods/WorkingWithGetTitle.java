package webDriverMethods;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class WorkingWithGetTitle {
public static void main(String[] args) {
	
	WebDriver driver = new ChromeDriver();
	driver.get("https: www.facebook.com");
	
	String actualTitle = driver.getTitle();
	String expectedTitle = "Facebook - log in or sign up";
	
	if(actualTitle.equals(expectedTitle))
		System.out.println("login page displayed successfully");
	
	else
		System.out.println("login page is not displayed");
}
}
