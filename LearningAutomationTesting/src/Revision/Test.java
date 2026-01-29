package Revision;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.Keys;

public class Test {
    public static void main(String[] args) throws InterruptedException {

        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.get("https: www.youtube.com");

        WebElement searchTextField = driver.findElement(By.name("search_query"));
        searchTextField.sendKeys("Haryanvi songs 2025" + Keys.ENTER);
        
     WebDriver driver2 = new FirefoxDriver();
     driver2.manage().window().maximize();
     driver2.get("https: www.youtube.com");

     WebElement searchTextField1 = driver2.findElement(By.name("search_query"));
     searchTextField1.sendKeys("Haryanvi songs 2025" + Keys.ENTER);

          driver.quit();
    }
}
