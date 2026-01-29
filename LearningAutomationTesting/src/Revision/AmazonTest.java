package Revision;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class AmazonTest {
public static void main(String[] args) {
	
	WebDriver driver= new ChromeDriver();
	driver.get("https: www.amazon.com");
	driver.manage().window().maximize();
	
	WebElement continueshopping = driver.findElement(By.className("a-button-text"));
	continueshopping.click();
	
 	WebElement addressdismiss = driver.findElement(By.className("a-button-input"));
 	addressdismiss.click();
	
	driver.findElement(By.id("twotabsearchtextbox")).sendKeys("laptops");


	
	}
}

