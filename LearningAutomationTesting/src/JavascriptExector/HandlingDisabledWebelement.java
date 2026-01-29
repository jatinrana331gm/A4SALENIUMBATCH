package JavascriptExector;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class HandlingDisabledWebelement {
public static void main(String[] args) throws InterruptedException {
	WebDriver driver = new ChromeDriver();
	driver.manage().window().maximize();
	driver.get("https://demoapps.qspiders.com/ui?scenario=1");
	
	Thread.sleep(3000);
	driver.findElement(By.xpath("//li[text()='Disabled']")).click();
	Thread.sleep(3000);
	JavascriptExecutor j = (JavascriptExecutor) driver;
	j.executeScript("arguments[0].value='Jatin'",driver.findElement(By.id("name")));
}
}
