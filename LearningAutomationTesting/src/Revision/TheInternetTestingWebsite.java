package Revision;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class TheInternetTestingWebsite {
public static void main(String[] args) {
	WebDriver driver = new ChromeDriver();
	driver.get("https: the-internet.herokuapp.com/login");
	
	WebElement username = driver.findElement(By.id("username"));
	username.sendKeys("ranaji");

	WebElement password = driver.findElement(By.id("password"));
	password.sendKeys("1222334");
	
	WebElement loginButton = driver.findElement(By.tagName("button"));
	loginButton.click();

}
}
