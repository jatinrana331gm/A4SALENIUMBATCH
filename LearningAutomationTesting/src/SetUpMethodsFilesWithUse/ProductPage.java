package SetUpMethodsFilesWithUse;

import java.io.File;
import java.io.IOException;
import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.io.FileHandler;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class ProductPage {
	WebDriver driver;
	WebDriverWait wait;

	public ProductPage(WebDriver driver) {
		this.driver = driver;
		this.wait = new WebDriverWait(driver, java.time.Duration.ofSeconds(10));
	}

	// Verify title
	public void verifyTitle(String expectedTitle) {
		WebElement titleElement = wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("productTitle")));
		String pageTitle = titleElement.getText();
		System.out.println("Product Title: " + pageTitle);

		if (pageTitle.contains(expectedTitle)) {
			System.out.println("Title PASS");
		} else {
			System.out.println("Title FAIL");
		}
	}

	// Get price with scroll & highlight
	public void getPrice() {
		WebElement priceElement = wait
				.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//span[@class='a-price-whole']")));
		JavascriptExecutor j = (JavascriptExecutor) driver;
		j.executeScript("arguments[0].scrollIntoView(true);", priceElement);
		j.executeScript("arguments[0].style.border='3px solid red'", priceElement);

		String priceText = priceElement.getText();
		System.out.println("Product Price: " + priceText);
	}

	// Total search results count
	public void totalResultsCount() {
		int resultsCount = driver.findElements(By.xpath("//span[contains(@class,'a-size-medium')]")).size();
		System.out.println("Total products found: " + resultsCount);
	}

	// Screenshot
	public void takeScreenshot() throws IOException {
		File folder = new File("./Screenshots");
		if (!folder.exists())
			folder.mkdir();

		File src = ((TakesScreenshot) driver).getScreenshotAs(OutputType.FILE);
		File dest = new File("./Screenshots/iphone_" + System.currentTimeMillis() + ".png");
		FileHandler.copy(src, dest);
		System.out.println("Screenshot captured!");
	}
}
