package Revision;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Vedarambh {
	public static void main(String[] args) throws InterruptedException {
		WebDriver driver = new ChromeDriver();
		driver.get("https://vedarambhin.vercel.app/register");
		Thread.sleep(2000);
		driver.findElement(By.xpath("//input[@placeholder='Full Name']")).sendKeys("chandan ji");
		driver.findElement(By.xpath("//input[@placeholder='Email']")).sendKeys("chandanji123@gmail.com");
		driver.findElement(By.xpath("//input[@placeholder='Password']")).sendKeys("chandan122");
		driver.findElement(By.xpath("//input[@placeholder='Confirm Password']")).sendKeys("chandan122");
		driver.findElement(By.xpath("//input[@placeholder='Institution Name']")).sendKeys("GuruDev");
		driver.findElement(By.xpath("//input[@placeholder='Class']")).sendKeys("tenth");
		driver.findElement(By.xpath("//button[text ()='Register']")).click();
	}
}
