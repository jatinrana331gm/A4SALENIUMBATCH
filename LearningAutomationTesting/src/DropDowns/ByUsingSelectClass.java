package DropDowns;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ISelect;
import org.openqa.selenium.support.ui.Select;

public class ByUsingSelectClass {
	public static void main(String[] args) {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://www.facebook.com/r.php?entry_point=login");

		WebElement day = driver.findElement(By.id("day"));

		Select s = new Select(day);
		s.selectByValue("22");

		WebElement month = driver.findElement(By.id("month"));
		Select s2 = new Select(month);
		s2.selectByIndex(8);

		WebElement year = driver.findElement(By.id("year"));
		Select s3 = new Select(year);

		s3.selectByVisibleText("2010");

	}
}
