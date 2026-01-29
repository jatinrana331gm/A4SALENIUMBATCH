package com.LearningBasicsAssignments;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Assignment4 {
	public static void main(String[] args) throws InterruptedException {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
		Thread.sleep(2000);

		// verify Title
		String actualUrl = "https://opensource-demo.orangehrmlive.com/web/index.php/auth/login";
		String expectedUrl = driver.getCurrentUrl();
		if (actualUrl.equals(expectedUrl))
			System.out.println("login page displayed successfully");
		else
			System.out.println("login page is nor displayed successfully");

		// title
		String actualTitle = "OrangeHRM";
		String expectedTitle = driver.getTitle();
		if (actualTitle.equals(expectedTitle))
			System.out.println("OrangeHRM is correct title");
		else
			System.out.println("wrong OrangeHRM title");

		WebElement userName = driver.findElement(By.name("username"));
		userName.sendKeys("Admin");

		WebElement passWord = driver.findElement(By.name("password"));
		passWord.sendKeys("admin123");

		WebElement login = driver.findElement(By.className("oxd-button"));
		login.click();

		// after login admin
		Thread.sleep(2000);
		WebElement pimClick = driver.findElement(By.linkText("PIM"));
		pimClick.click();

		// Employee information
		Thread.sleep(2000);
		WebElement AddEmployee = driver.findElement(By.linkText("Add Employee"));
		AddEmployee.click();

		Thread.sleep(2000);
		WebElement firstNames = driver.findElement(By.name("firstName"));
		firstNames.sendKeys("jatin");

		WebElement middleNames = driver.findElement(By.name("middleName"));
		middleNames.sendKeys("jatin123@");

		WebElement lastnames = driver.findElement(By.name("lastName"));
		lastnames.sendKeys("rana");
		Thread.sleep(2000);

		WebElement creditLoginDetails = driver.findElement(By.className("oxd-switch-input"));
		creditLoginDetails.click();

		WebElement usernames1 = driver.findElement(By.xpath("(//input[@class='oxd-input oxd-input--active'])[3]"));
		usernames1.sendKeys("jatin");
		Thread.sleep(2000);

		WebElement pass2 = driver.findElement(By.xpath("(//input[@type='password'])[1]"));
		pass2.sendKeys("jatin1071");
		Thread.sleep(2000);

		WebElement conformpass2 = driver.findElement(By.xpath("(//input[@type='password'])[2]"));
		conformpass2.sendKeys("jatin1071");
		Thread.sleep(2000);

		WebElement savebutton = driver.findElement(By.xpath("//button[text ()=' Save ']"));
		savebutton.click();
		Thread.sleep(2000);

	}
}
