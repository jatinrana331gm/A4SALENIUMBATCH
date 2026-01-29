package com.LearningBasics;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Practice1 {
    public static void main(String[] args) throws InterruptedException {

//          1. Launch Browser
        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();

//          2. Open Application
        driver.get("https: testautomationpractice.blogspot.com/");

//          3. Enter Name
        driver.findElement(By.id("name")).sendKeys("Jatin");

//          4. Enter Email
        driver.findElement(By.id("email")).sendKeys("jatin@test.com");

//          5. Click Button
        driver.findElement(By.id("alertBtn")).click();

//          6. Handle Alert
        Alert alert = driver.switchTo().alert();
        alert.accept();

        Thread.sleep(2000);

//          7. Click an Image
        driver.findElement(By.xpath("( img)[1]")).click();

//          8. Validation
        String title = driver.getTitle();
        System.out.println("Page Title: " + title);

//          9. Close Browser
        Thread.sleep(3000);
        driver.quit();
    }
}
