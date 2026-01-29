package OperationalMethods;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class Operational2All {
	public static void main(String[] args) throws InterruptedException {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://demoapps.qspiders.com/ui/dropdown/multiSelect?sublist=1");

		Thread.sleep(2000);
		
		WebElement dropdown = driver.findElement(By.id("select-multiple-native"));
		Select s = new Select(dropdown);
		System.out.println(s.isMultiple());

		for (int i = 0; i < 4; i++) {
			s.selectByIndex(i);
		}

		List<WebElement> selectedOptions = s.getAllSelectedOptions();
		for (WebElement Option : selectedOptions) {
			System.out.println(Option.getText());
		}

		System.out.println("===================================================");

		WebElement firstoption = s.getFirstSelectedOption();
		System.out.println(firstoption.getText());

		System.out.println("===================================================");

		WebElement allOptions = s.getWrappedElement();
		System.out.println(allOptions.getText());
	}
}
