package Popups;

import java.time.Duration;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class FileUploadPopups {
	public static void main(String[] args) {

		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		driver.get("https://demoapps.qspiders.com/ui/fileUpload?sublist=0");

		driver.findElement(By.id("resume")).sendKeys("C:\\MANUAL _TESTING\\Resumes\\6. Ashwani resume(02) (1).pdf");
		// window v clipbpoard
	}
}
