package Revision;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Omayo {
public static void main(String[] args) throws InterruptedException {
WebDriver driver = new ChromeDriver();
driver.get("https: omayo.blogspot.com");
driver.manage().window().maximize();
Thread.sleep(2000);
driver.findElement(By.linkText("Open a popup window")).click();
 Thread.sleep(2000);
driver.navigate().to("https: www.redbus.com");
 Thread.sleep(2000);
driver.navigate().forward();
 Thread.sleep(2000);
driver.navigate().back();

 Thread.sleep(2000);


driver.quit();
}
}
