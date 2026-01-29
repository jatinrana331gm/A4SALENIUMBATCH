package Revision;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Practice {

    private static String currenturl;

    public static void main(String[] args) {
        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();
        // inputs practice 1
//	driver.get("https://practice.expandtesting.com/inputs");
//	 driver.findElement(By.id("input-number")).sendKeys("1234567890");
//	 
//	 driver.findElement(By.id("input-text")).sendKeys("hello guys");
//	 
//	 driver.findElement(By.id("input-password")).sendKeys("ronak321");
//	 
//	 driver.findElement(By.id("input-date")).sendKeys("27-12-2025");

        // done 1 practice 
        // practice 2 login page 
//	 driver.get("https://practice.expandtesting.com/login");
//	 driver.findElement(By.id("username")).sendKeys("practice");
//	 
//	 driver.findElement(By.id("password")).sendKeys("SuperSecretPassword!");
//	 
//	 driver.findElement(By.id("submit-login")).click();
        //done 
        // practice 3  register page
//	 driver.get("https://practice.expandtesting.com/register");
//	 
//	 driver.findElement(By.id("username")).sendKeys("sonurana");
//	 
//	 driver.findElement(By.id("password")).sendKeys("sonurana322");
//	 
//	 driver.findElement(By.id("confirmPassword")).sendKeys("sonurana322");
//	 
//	 driver.findElement(By.className("btn-primary")).click();
        //done 
        // practice 4 forgot password
//	driver.get("https://practice.expandtesting.com/forgot-password");
//	
//	driver.findElement(By.id("email")).sendKeys("practice122@gmail.com");
//		driver.findElement(By.className("btn")).click();
//	driver.get("https://practice.expandtesting.com/forgot-password");
//	driver.findElement(By.id("email")).sendKeys("practice122@gmail.com");
//	
//	driver.findElement(By.className("btn")).click();
//
//	String currentUrl = driver.getCurrentUrl();
//	System.out.println("Current URL: " + currentUrl);
//
//	if (currentUrl.contains("expandtesting.com")) {
//	    System.out.println("✅ Test Passed: Redirect successful");
//	} else {
//	    System.out.println("❌ Test Failed");
//	}
        // practice 5 otp login 
        driver.get("https://practice.expandtesting.com/otp-login");
        WebElement email = driver.findElement(By.id("email"));
        email.sendKeys("practice@expandtesting.com");

        WebElement sendotp = driver.findElement(By.id("btn-send-otp"));
        sendotp.click();

        WebElement otp = driver.findElement(By.id("otp"));
        otp.sendKeys("214365");

        WebElement verify = driver.findElement(By.id("btn-send-verify"));
        verify.click();

        String currentUrl = driver.getCurrentUrl();
        System.out.println("Current URL: " + currentUrl);
        String actualUrl = "https://practice.expandtesting.com/secure";

        String getTitle = driver.getTitle();
        String actualTitle = "Secure Page page for Automation Testing Practice";

        System.out.println("title is :" + getTitle);

        if (currentUrl.equals(actualUrl)) {
            System.out.println("url is same"); 
        }else {
            System.out.println("not same");
        }

        if (getTitle.equals(actualTitle)) {
            System.out.println("title is ok"); 
        }else {
            System.out.println("wrong title");
        }

        driver.quit();
    }
}
