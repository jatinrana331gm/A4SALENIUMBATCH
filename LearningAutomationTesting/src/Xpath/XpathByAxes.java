package Xpath;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class XpathByAxes {
	public static void main(String[] args) throws InterruptedException {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://blinkit.com/");

		driver.findElement(By.xpath("//button[text()='Detect my location']")).click();
		Thread.sleep(6000);

		WebElement search = driver
				.findElement(By.xpath("//div[@class='SearchBar__AnimationWrapper-sc-16lps2d-1 iJnYYS']"));
		search.click();
		Thread.sleep(3000);

		driver.findElement(By.xpath("//input[@class='SearchBarContainer__Input-sc-hl8pft-3 irVxjq']"))
				.sendKeys("vegetables");
		Thread.sleep(2000);

		String  productName ="//div[@class='tw-text-300 tw-font-semibold tw-line-clamp-2']";
List<WebElement> vegetables= driver.findElements(By.xpath(productName));
for(WebElement veg :vegetables )
{
	String name = veg.getText();
	String priceXpath ="//div[text() ="+]/../../..//div[@class=tw-text-200 tw-font-sem[bold]"
}
//		List<WebElement> vegetables = driver.findElements(By.xpath(
//				"//div[@class='tw-relative tw-flex tw-h-full tw-flex-col tw-items-start tw-gap-0.5 tw-pb-3 tw-bg-indigo-050 tw-border-[0.5px] tw-border-grey-200']"));
//		System.out.println(vegetables.size());

//		List<WebElement> vegetables = driver.findElements(By.xpath("//div[@class='tw-flex tw-w-full tw-flex-col']"));

//		for (WebElement names : vegeNames) {
//			System.out.println(names.getText());
//			System.out.println("===");
//		}

//		for (WebElement features : vegetables) {
//			System.out.println(features.getText());
//			System.out.println("=============================");
//		}
//		driver.findElement(By.xpath(
//				"//div[text()='Amul Taaza Toned Milk']/ancestor::div[@class='tw-flex tw-w-full tw-flex-col']/descendant::div[text()='ADD']"))
//				.click();
//
//		Thread.sleep(2000);
//		driver.findElement(By.xpath(
//				"//div[text()='Amul Taaza Toned Milk - Pack of 2']/ancestor::div[@class='tw-flex tw-w-full tw-flex-col']/descendant::div[text()='ADD']"))
//				.click();

//		Thread.sleep(5000);
//		driver.findElement(By.xpath(
//				"//div[@class='CartButton__Button-sc-1fuy2nj-5 gRSsdk']/ancestor::div[@class='CartButton__Container-sc-1fuy2nj-3 eOczDn']/descendant::div[text() = '2']"))
//				.click();
//
//		Thread.sleep(5000);
//		driver.findElement(By.xpath(
//				"//div[text()='Login to Proceed']/ancestor::div[@class='CheckoutStrip__AmountContainer-sc-1fzbdhy-17 ilqCAS']/descendant::div[@class='CheckoutStrip__Icon-sc-1fzbdhy-15 ffuOGj']"))
//				.click();
//  direct 
//		driver.findElement(By.xpath(
//				"//div[text()='Amul Taaza Toned Milk']/ancestor::div[@class='Product__UpdatedContentContainer-sc-11dk8zk-7 bekgjj']/descendant::div[text()='ADD']"))
//				.click();
	}
}
