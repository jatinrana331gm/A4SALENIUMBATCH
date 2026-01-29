package Revision2;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class ContextClick {
public static void main(String[] args) {
	WebDriver driver = new ChromeDriver();
	driver.manage().window().maximize();
	
	driver.get("https://paytm.com/");
	
	WebElement download = driver.findElement(By.xpath("//img[@alt='Download App']"));
	Actions a = new Actions(driver);
	a.contextClick(download).perform();
	
}
}
