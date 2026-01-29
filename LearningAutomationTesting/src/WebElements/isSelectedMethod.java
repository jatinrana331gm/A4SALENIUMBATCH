package WebElements;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class isSelectedMethod {
	public static void main(String[] args) {
		ChromeDriver driver = new ChromeDriver();

		driver.get("https://demowebshop.tricentis.com/login");

		WebElement checkbox = driver.findElement(By.id("RememberMe"));
		checkbox.clear();

		if (checkbox.isSelected())
			System.out.println("checkbox is already selected");

		else
			checkbox.click();
	}
}

