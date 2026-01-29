package DemoWebsiteSearchFunctionalityTesting;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class GeeksForGeeksRegistrationPage {
	public static void main(String[] args) throws InterruptedException {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://www.tutorialspoint.com/selenium/practice/selenium_automation_practice.php");

		Thread.sleep(2000);
		WebElement NameTextField = driver.findElement(By.id("name"));
		NameTextField.sendKeys("Rinku");

		driver.findElement(By.id("email")).sendKeys("rinku2323@gmail.com");
		driver.findElement(By.id("gender")).click();
		driver.findElement(By.id("mobile")).sendKeys("1234567890");
		driver.findElement(By.id("dob")).sendKeys("28-12-2025");
		driver.findElement(By.id("subjects")).sendKeys("Regisration automation testing");
		driver.findElement(By.id("hobbies")).click();

		Thread.sleep(2000);
//	driver.findElement(By.id("picture")).click();
		driver.findElement(By.id("picture"))
				.sendKeys("C:\\Users\\jatin\\Downloads\\pexels-john-callery-3749962-5714419.jpg");

		driver.findElements(By.id("picture")).get(1).sendKeys("New Delhi, India");

		Select state = new Select(driver.findElement(By.id("state")));
		state.selectByVisibleText("NCR");

		Select city = new Select(driver.findElement(By.id("city")));
		city.selectByVisibleText("Agra");

		Thread.sleep(2000);
		driver.findElement(By.className("btn-primary")).click();
		WebElement btn = driver.findElement(By.className("btn-primary"));
		System.out.println(btn.isEnabled()); // true

	}
}
