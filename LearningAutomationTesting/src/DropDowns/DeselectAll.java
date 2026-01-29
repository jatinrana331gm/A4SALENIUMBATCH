package DropDowns;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class DeselectAll {
	public static void main(String[] args) throws InterruptedException {

		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://demoapps.qspiders.com/ui/dropdown/multiSelect?sublist=1");

		Thread.sleep(4000);

		WebElement dropdown = driver.findElement(By.id("select-multiple-native"));
		Select s = new Select(dropdown);

		// ✅ Check multi-select
		if (s.isMultiple()) {

			int size = s.getOptions().size();

			// Select all options
			for (int i = 0; i < size; i++) {
				s.selectByIndex(i);
				Thread.sleep(1000);
			}

			// Deselect all
			Thread.sleep(2000);
			s.deselectAll();
		}

		driver.quit();
	}
}
