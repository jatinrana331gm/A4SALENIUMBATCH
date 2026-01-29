package DemoWebsiteSearchFunctionalityTesting;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Searching {
	public static void main(String[] args) throws InterruptedException {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://demowebshop.tricentis.com/");

		String realUrl = "https://demowebshop.tricentis.com/";
		String actualUrl = driver.getCurrentUrl();
		System.out.println(actualUrl);

		if (realUrl.equals(actualUrl))
			System.out.println("page is same and pass ");
		else
			System.out.println("page is different and fails");

		String realTitle = "Demo Web Shop";
		String actualTitle = driver.getTitle();
		System.out.println(actualTitle);
		if (realTitle.equals(actualTitle))
			System.out.println("title is same and pass");
		else
			System.out.println("title is different and fails");

		WebElement searchtextfield = driver.findElement(By.id("small-searchterms"));
		searchtextfield.sendKeys("Simple Computer");

		WebElement searchbutton = driver.findElement(By.className("search-box-button"));
		searchbutton.click();

		// next page simple computer after search button click
		String realurl2 = "https://demowebshop.tricentis.com/search?q=Simple+Computer";
		String actualurl1 = driver.getCurrentUrl();
		System.out.println(actualurl1);
		if (realurl2.equals(actualurl1))
			System.out.println("this is simple computer page and pass");
		else
			System.out.println("this is not simple computer page and fais");
		// title verify 2nd
		String realTitle2 = "Demo Web Shop. Search";
		String actualTitle2 = driver.getTitle();
		System.out.println(actualTitle2);
		if (realTitle2.equals(actualTitle2))
			System.out.println("page is same and passed");
		else
			System.out.println("page is not same and fails");

		driver.findElement(By.className("product-box-add-to-cart-button")).click();
		Thread.sleep(2000);

		WebElement ProcessorradioButton = driver.findElement(By.id("product_attribute_75_5_31_96"));
		ProcessorradioButton.click();

		WebElement RamRadioButton = driver.findElement(By.id("product_attribute_75_6_32_99"));
		RamRadioButton.click();

		WebElement Hddradiobutton = driver.findElement(By.id("product_attribute_75_3_33_103"));
		Hddradiobutton.click();

		WebElement SoftwareCheckboxImageViewer = driver.findElement(By.id("product_attribute_75_8_35_107"));
		SoftwareCheckboxImageViewer.click();
		WebElement SoftwareCheckboxOfficeSuite = driver.findElement(By.id("product_attribute_75_8_35_108"));
		SoftwareCheckboxOfficeSuite.click();

		WebElement AddToCartButton = driver.findElement(By.id("add-to-cart-button-75"));
		AddToCartButton.click();

	driver.quit();
	}
}
