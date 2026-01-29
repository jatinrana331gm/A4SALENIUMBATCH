package Revision;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class WebElementMethodsGetText {
	public static void main(String[] args) throws InterruptedException {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://demowebshop.tricentis.com/login");
		Thread.sleep(2000);

		WebElement Email = driver.findElement(By.id("Email"));
		Email.sendKeys("efefgrrgre@gmail.com");

		WebElement password = driver.findElement(By.id("Password"));
		password.sendKeys("12232");

//		WebElement login = driver.findElement(By.xpath("//input[@value='Log in']"));
//		login.click();

		// now webemelemts use
		Email.clear();
		Thread.sleep(1000);
		Email.sendKeys("dfgsegerg@gmail.com");

		Thread.sleep(1000);
		password.clear();
		password.sendKeys("wefsefegvev");

	}
}
