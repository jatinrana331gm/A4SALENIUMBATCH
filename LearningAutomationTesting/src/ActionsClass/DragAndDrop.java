package ActionsClass;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class DragAndDrop {
	public static void main(String[] args) throws InterruptedException {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://demoapps.qspiders.com/ui/dragDrop/dragToCorrect?sublist=2");

		Thread.sleep(2000);
		WebElement laptopchargerdrag = driver.findElement(By.xpath("//div[text()='Laptop Charger']"));
		WebElement laptopchargerdrop = driver.findElement(By.xpath("//div[text()='Laptop Accessories']"));

		Thread.sleep(2000);
		WebElement mobilecoverdrag = driver.findElement(By.xpath("//div[text()='Mobile Cover']"));
		WebElement mobilecoverdrop = driver.findElement(By.xpath("//div[text()='Mobile Accessories']"));

		Thread.sleep(2000);

		WebElement laptopcoverdrag = driver.findElement(By.xpath("//div[text()='Laptop Cover']"));
		WebElement laptopcoverdrop = driver.findElement(By.xpath("//div[text()='Laptop Accessories']"));
		Thread.sleep(2000);

		WebElement drag = driver.findElement(By.xpath("//div[text()='Mobile Charger']"));
		WebElement drop = driver.findElement(By.xpath("//div[text()='Mobile Accessories']"));

		Thread.sleep(2000);

		Actions a2 = new Actions(driver);
		Thread.sleep(2000);
		a2.dragAndDrop(laptopchargerdrag, laptopchargerdrop).perform();

		Actions a3 = new Actions(driver);
		Thread.sleep(2000);
		a3.dragAndDrop(mobilecoverdrag, mobilecoverdrop).perform();

		Actions a = new Actions(driver);
		Thread.sleep(2000);
		a.dragAndDrop(laptopcoverdrag, laptopcoverdrop).perform();

		Actions a4 = new Actions(driver);
		Thread.sleep(2000);
		a4.dragAndDrop(drag, drop).perform();
	}
}
