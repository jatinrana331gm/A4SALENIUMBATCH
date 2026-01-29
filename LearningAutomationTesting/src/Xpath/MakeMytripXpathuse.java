package Xpath;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class MakeMytripXpathuse {
	public static void main(String[] args) throws InterruptedException {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://www.makemytrip.com/");
		Thread.sleep(4000);

		driver.findElement(By.xpath(
				"//img[contains(@src,'https://jsak.mmtcdn.com/pwa/platform-myra-ui/static/sub_icons/close-icon.png')]"))
				.click();
		Thread.sleep(3000);
		driver.findElement(By.xpath("//span[contains (@class,'commonModal__close')]")).click();

		driver.findElement(By.xpath(
				"//span[text()='Buses']/ancestor::li[@class='menu_Buses']/descendant::span[@class='headerIconTextAlignment chNavText darkGreyText']"))
				.click();

		Thread.sleep(2000);
		driver.findElement(By.xpath("//button[@id='search_button']")).click();

//		Thread.sleep(4000);
		driver.findElement(By.xpath(
				"//span[text()='23:20']/ancestor::div[@id='listing-bus-card-3461184']/descendant::button[text()='Select Seats']"))
				.click();

		// select

		Thread.sleep(2000);
		driver.findElement(By
				.xpath("//img[@src='/bus-mmt-next/_next/image?url=%2Fbus-mmt-next%2FSleeper_Available.png&w=64&q=75']"))
				.click();

		Thread.sleep(3000);
		driver.findElement(By.xpath("//div[text()='ISBT KASHMIRI GATE INSIDE ARRIVAL PLATFORM NEAR 53 AND 54']"))
				.click();
		
//		Thread.sleep(2000);
//		driver.findElement(By.xpath("//div[text()='Kalpi Road opposite Kotwali Thana near Raj Ratan tour and travels']")).click();
		
		
	}

}

//driver.findElement(By.xpath("//p[@class='BusCard_listName__4GI_0' and text() ='Laxmi holidays']/ancestor::div[@id='listing-bus-card-7006986']/descendant::button[text()='Select Seats']")).click();

// p[@class='BusCard_listName__4GI_0' and text() ='Laxmi
// holidays']/ancestor::div[@id='listing-bus-card-7006986']/descendant::button[text()='Select
// Seats']
