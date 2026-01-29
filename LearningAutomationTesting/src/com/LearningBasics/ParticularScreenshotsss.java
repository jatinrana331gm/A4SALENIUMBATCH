package com.LearningBasics;

import java.io.File;
import java.io.IOException;

import org.openqa.selenium.By;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.io.FileHandler;

public class ParticularScreenshotsss {
	public static void main(String[] args) throws InterruptedException, IOException {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://demowebshop.tricentis.com/");
//	Thread.sleep(5000);

		// full webpage screenshot
		WebElement logo = driver.findElement(By.cssSelector("img[alt='Tricentis Demo Web Shop\']"));
		File src = logo.getScreenshotAs(OutputType.FILE);
		File dest = new File("./Screenshots/logi.png");
		FileHandler.copy(src, dest);

	}
}
