package Revision;

import java.util.List;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class WebElementsMethodsuse {
    public static void main(String[] args) throws InterruptedException {

        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.get("https://www.flipkart.com");

        Thread.sleep(2000);

        // Close login popup if it appears
        if (driver.findElements(By.xpath("//span[text()='✕']")).size() > 0) {
            driver.findElement(By.xpath("//span[text()='✕']")).click();
        }

        // 1st Search
        WebElement search = driver.findElement(By.name("q"));
        search.sendKeys("iphones 16");

        WebElement submit = driver.findElement(By.xpath("//button[@type='submit']"));
        submit.click();

        Thread.sleep(5000);

        // 2nd Search
        search = driver.findElement(By.name("q"));
        search.clear();
        search.sendKeys("redmi note 13 5g");

        submit = driver.findElement(By.xpath("//button[@type='submit']"));
        submit.click();

        Thread.sleep(5000);

        // 3rd Search
        search = driver.findElement(By.name("q"));
        search.clear();
        search.sendKeys("laptops");

        submit = driver.findElement(By.xpath("//button[@type='submit']"));
        submit.click();

        Thread.sleep(5000);

        // -------- PRINT PRODUCT DETAILS --------

        List<WebElement> names = driver.findElements(
                By.xpath("//div[contains(@class,'_4rR01T') or contains(@class,'s1Q9rs')]"));

        List<WebElement> prices = driver.findElements(By.xpath("//div[contains(@class,'_30jeq3')]"));

        System.out.println("------ LAPTOP PRODUCT LIST ------");

        for (int i = 0; i < names.size() && i < prices.size(); i++) {
            System.out.println((i + 1) + ". " + names.get(i).getText() + "  -->  " + prices.get(i).getText());
        }

        driver.quit();
    }
}
