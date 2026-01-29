package Revision;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class Practice2 {
	public static void main(String[] args) {
		WebDriver driver = new ChromeDriver();

		// signup https://book-library-swart.vercel.app/login
		driver.get("https://www.facebook.com/r.php?entry_point=login");

		WebElement firstname = driver.findElement(By.name("firstname"));
		firstname.sendKeys("aman");
		WebElement lastname = driver.findElement(By.name("lastname"));
		lastname.sendKeys("dahiya");

// dob
		WebElement day = driver.findElement(By.id("day"));
		Select selectDay = new Select(day);
		selectDay.selectByVisibleText("15");

		WebElement month = driver.findElement(By.id("month"));
		Select selectMonth = new Select(month);
		selectMonth.selectByVisibleText("Jan");

		WebElement year = driver.findElement(By.id("year"));
		Select selectYear = new Select(year);
		selectYear.selectByVisibleText("2000");

		driver.findElement(By.id("sex")).click();

		WebElement mobileno = driver.findElement(By.name("reg_email__"));
		mobileno.sendKeys("1234567890");

		WebElement newpassword = driver.findElement(By.id("password_step_input"));
		newpassword.sendKeys("amandahiya23");

		driver.findElement(By.name("websubmit")).click();

//	driver.quit();
	}
}
