package Revision;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Youtube {
	public static void main(String[] args) throws InterruptedException {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://www.youtube.com/");

		Thread.sleep(2000);
		driver.findElement(By.xpath("//input[@name='search_query']")).sendKeys("kalu ki galat family" + Keys.ENTER);
		Thread.sleep(3000);

		driver.findElement(By.xpath(
				"//yt-formatted-string[text()='भूत फस गया लीलू क || kkgf || Episode 95']/ancestor::ytd-video-renderer[@class='style-scope ytd-vertical-list-renderer']/descendant::img[@style='background-color: transparent;']"))
				.click();
		Thread.sleep(2000);
		driver.findElement(By.xpath("//button[@class='ytp-fullscreen-button ytp-button']")).click();

	}
}
