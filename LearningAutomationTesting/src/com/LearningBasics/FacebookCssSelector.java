package com.LearningBasics;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class FacebookCssSelector {
	public static void main(String[] args) {
		WebDriver driver = new ChromeDriver();
		driver.get("https://www.facebook.com");
		driver.manage().window().maximize();
		driver.findElement(By.cssSelector("[href='/r.php?entry_point=login']")).click();

		driver.findElement(By.cssSelector("[name='firstname']")).sendKeys("jatin");
		driver.findElement(By.cssSelector("[name='lastname\']")).sendKeys("rana");
		WebElement dob = driver.findElement(By.cssSelector("[name='birthday_day']"));
		dob.sendKeys("22");

		driver.findElement(By.cssSelector("[name='birthday_month']")).sendKeys("Jul");
		driver.findElement(By.cssSelector("[name='birthday_year']")).sendKeys("2002");

		driver.findElement(By.cssSelector("[class='_8esa'][value='2']")).click();

		driver.findElement(By.cssSelector("[name='reg_email__']")).sendKeys("8571880937");
		driver.findElement(By.cssSelector("[name='reg_passwd__']")).sendKeys("jatin123@");

		driver.findElement(By.cssSelector("[name='websubmit']")).click();

	}
}
