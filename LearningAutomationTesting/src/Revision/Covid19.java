package Revision;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Covid19 {
public static void main(String[] args) throws InterruptedException {
	WebDriver driver = new ChromeDriver();
	driver.manage().window().maximize();
	driver.get("https://www.cowin.gov.in/");
	Thread.sleep(2000);
	driver.findElement(By.xpath("//label[text ()='By District']")).click();
	driver.findElement(By.xpath("//span[text ()='Select Your State']")).sendKeys("Haryana");
	
	
	
	
	
	
	
	
	
	
	
}
}
