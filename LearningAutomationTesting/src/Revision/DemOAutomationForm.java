package Revision;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class DemOAutomationForm {
public static void main(String[] args) {
	WebDriver driver = new ChromeDriver();
	driver.get("https:www.techlistic.com/p/selenium-practice-form.html");
//	  Demo Automation Practice Form
	
	driver.manage().window().maximize();
	WebElement firstName = driver.findElement(By.name("firstname"));
	firstName.sendKeys("Jatin");

	WebElement lastName = driver.findElement(By.name("lastname"));
	lastName.sendKeys("Rana");
}
}
