package ActionsClass;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class DoubleClick {
	public static void main(String[] args) throws InterruptedException {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://omayo.blogspot.com/");

		Thread.sleep(5000);
		Actions a = new Actions(driver);
		a.doubleClick(driver.findElement(By.xpath("//button[@ondblclick='dblclickAlert()']"))).perform();
		driver.switchTo().alert().accept();
	}
}
