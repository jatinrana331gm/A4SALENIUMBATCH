package FlipkartTestingAll;

import java.io.File;
import java.io.IOException;
import java.time.Duration;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.Keys;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.io.FileHandler;

public class Amazon3 {
	public static void main(String[] args) throws IOException {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.get("https://www.amazon.in/");
		driver.findElement(By.id("twotabsearchtextbox")).sendKeys("iphone",Keys.ENTER);
		driver.findElement(By.xpath("//span[contains(text(),'iPhone 16 Pro')]")).click();
		String parentsession = driver.getWindowHandle();
		Set<String> allsession = driver.getWindowHandles();
		
		for(String ids:allsession)
		{
			if(!ids.equals(parentsession))
			{
				driver.switchTo().window(ids);
			}
		}	
		// verify title
		WebElement titleElement = driver.findElement(By.id("productTitle"));
		String actualTitle = "iPhone 16 Pro 128 GB: 5G Mobile Phone with Camera Control, 4K 120 fps Dolby Vision and a Huge Leap in Battery Life. Works with AirPods; White Titanium";
		String pageTitle = titleElement.getText();

		if(pageTitle.contains(actualTitle)) { 
		    System.out.println("Title PASS");
		} else {
		    System.out.println("Title FAIL");
		}
	
		WebElement productTitle = driver.findElement(By.id("productTitle"));
		String productText=productTitle.getText();
		System.out.println("Product Title :" + " " + productText);
		
		WebElement productPrice = driver.findElement(By.xpath("//span[@id='productTitle']/ancestor::div[@class='centerColAlign']/descendant::span[@class='a-price-whole']"));
		// Scroll to element
				JavascriptExecutor j = (JavascriptExecutor) driver;
				j.executeScript("arguments[0].scrollIntoView(true);", productPrice);
				
		String productPriceText=productPrice.getText();
		System.out.println("Product Price :" + " " + productPriceText);
		
		System.out.println("===============");
		int resultsCount = driver.findElements(By.xpath("//span[contains(@class,'a-size-medium')]")).size();
		System.out.println("Total products found: " + resultsCount);

		TakesScreenshot t = (TakesScreenshot) driver;
		File src = t.getScreenshotAs(OutputType.FILE);
		File dest = new File("./Screenshots/iphone16Pro2.png");
		FileHandler.copy(src, dest);
		
		//		driver.switchTo().window(parentsession);
     	driver.quit();
	}
}
