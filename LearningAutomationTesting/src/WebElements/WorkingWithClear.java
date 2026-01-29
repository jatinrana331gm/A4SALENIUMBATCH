package WebElements;

import org.openqa.selenium.By;
import org.openqa.selenium.Dimension;
import org.openqa.selenium.Point;
import org.openqa.selenium.Rectangle;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class WorkingWithClear {
	public static void main(String[] args) throws InterruptedException {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://demowebshop.tricentis.com/login");

		WebElement email = driver.findElement(By.name("Email"));
		email.sendKeys("efefrfgrre@gmail.com");
		Thread.sleep(2000);
		email.clear();
		Thread.sleep(2000);
		email.sendKeys("amansingh@gmail.com");

		WebElement login = driver.findElement(By.xpath("//input[@value='Log in']"));
		login.click();

		Point p = driver.findElement(By.xpath("//input[@value='Log in']")).getLocation();
		int x = p.getX();
		int y = p.getY();

		System.out.println(x + " " + y);

		Dimension d = driver.findElement(By.xpath("//input[@value='Log in']")).getSize();
		int height = d.getHeight();
		int width = d.getWidth();
		System.out.println(height + " " + width);

		// mix

		Rectangle r = driver.findElement(By.xpath("//input[@value='Log in']")).getRect();
		int height1 = r.getHeight();
		int width1 = r.getWidth();
		int x1 = r.getX();
		int y1 = r.getY();

		System.out.println(height1 + "new " + " " + width1 + x1 + " " + y1);

		WebElement error = driver.findElement(
				By.xpath("//span[text()='Login was unsuccessful. Please correct the errors and try again.']"));

		System.out.println(error.getCssValue("font-size"));
		System.out.println(error.getCssValue("color"));
		System.out.println(error.getTagName());

	}
}
