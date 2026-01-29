package OperationalMethods;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebDriver.Options;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class OperationalMethods1 {
	public static void main(String[] args) throws InterruptedException {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://demoapps.qspiders.com/ui/dropdown/multiSelect?sublist=1");
		Thread.sleep(3000);
		WebElement dropdown = driver.findElement(By.id("select-multiple-native"));
		Thread.sleep(3000);
		Select s = new Select(dropdown);
		List<WebElement> allOptions = s.getOptions();
		for (WebElement options : allOptions) {
			System.out.println(options.getText());
		}
	}
}
