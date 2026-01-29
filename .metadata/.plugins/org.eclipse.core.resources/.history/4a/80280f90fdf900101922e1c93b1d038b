package Revision2;

import java.time.Duration;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class GempunditTestDropDown {
	public static void main(String[] args) {

		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.get("https://www.gempundit.com/");

		Select gemstone = new Select(driver.findElement(By.name("gemstone")));
		gemstone.selectByVisibleText("Pearl (Moti)");

		Select caratweight = new Select(driver.findElement(By.name("caratweight")));
		caratweight.selectByValue("7-9");

		Select price = new Select(driver.findElement(By.name("price")));
		price.selectByVisibleText("Rs.50,000 - Rs.100,000");

		driver.findElement(By.xpath("//button[@class='submitfindgems']")).click();

		String parentId = driver.getWindowHandle();

		Set<String> allIds = driver.getWindowHandles();
		for (String id : allIds) {
			if (!id.equals(parentId)) {
				driver.switchTo().window(id);
				break;
			}
		}

		JavascriptExecutor js = (JavascriptExecutor) driver;
		js.executeScript("window.scrollBy(0,600)");

		if (driver.findElements(By.xpath("//span[contains(@class,'closepopup')]")).size() > 0) {
			driver.findElement(By.xpath("//span[contains(@class,'closepopup')]")).click();
		}

		driver.findElement(By.xpath(
				"//a[@href='https://www.gempundit.com/gemstones/cultured-pearls']/descendant::span[text()='Cultured Pearls']"))
				.click();
		driver.quit();
	}
}
