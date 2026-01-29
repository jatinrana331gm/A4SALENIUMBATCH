package SetUpMethodsFilesWithUse;
import java.time.Duration;

import java.util.Set;
import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class AmazonPage {
    WebDriver driver;
    WebDriverWait wait;

    public AmazonPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    // Search product
    public void searchProduct(String productName) {
        driver.get("https://www.amazon.in/");
        driver.findElement(By.id("twotabsearchtextbox")).sendKeys(productName, Keys.ENTER);
    }

    // Click first non-sponsored product
    public void clickFirstProduct() {
        WebElement firstProduct = wait.until(ExpectedConditions.elementToBeClickable(
                By.xpath("(//span[contains(text(),'iPhone 16 Pro') and not(contains(text(),'Sponsored'))])[1]")));
        firstProduct.click();
    }

    // Switch to child window
    public void switchToChildWindow() {
        String parentWindow = driver.getWindowHandle();
        Set<String> allWindows = driver.getWindowHandles();
        for (String windowID : allWindows) {
            if (!windowID.equals(parentWindow)) {
                driver.switchTo().window(windowID);
            }
        }
    }
}
