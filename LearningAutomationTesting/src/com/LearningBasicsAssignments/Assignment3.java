package com.LearningBasicsAssignments;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Assignment3 {
    public static void main(String[] args) {

        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.get("https: demowebshop.tricentis.com/");

        
        String title = driver.getTitle();
        if (title.contains("Demo Web Shop")) {
            System.out.println("Page opened successfully");
        } else {
            System.out.println("Page not opened");
            driver.quit();
        }

       
        WebElement registerButton = driver.findElement(By.className("ico-register"));
        if (registerButton.isDisplayed()) {
            registerButton.click();
            System.out.println("Register button clicked");
        }

       
        WebElement genderRadioButton = driver.findElement(By.id("gender-male"));
        if (!genderRadioButton.isSelected()) {
            genderRadioButton.click();
        }

       
        WebElement firstName = driver.findElement(By.id("FirstName"));
        if (firstName.isEnabled()) {
            firstName.sendKeys("Ram");
        }

      
        WebElement lastName = driver.findElement(By.id("LastName"));
        lastName.sendKeys("Sharma");

      
        WebElement email = driver.findElement(By.id("Email"));
        email.sendKeys("ramsharma" + System.currentTimeMillis() + "@gmail.com");
       

       
        WebElement password = driver.findElement(By.id("Password"));
        password.sendKeys("ramsharma233");

      
        WebElement confirmPassword = driver.findElement(By.id("ConfirmPassword"));
        confirmPassword.sendKeys("ramsharma233");

    
        WebElement registerClick = driver.findElement(By.id("register-button"));
        if (registerClick.isEnabled()) {
            registerClick.click();
        }

       
        WebElement successMsg = driver.findElement(By.className("result"));
        if (successMsg.isDisplayed()) {
            System.out.println("Registration Successful");
            System.out.println(successMsg.getText());
        } else {
            System.out.println("Registration Failed");
        }

       
        driver.quit();
    }
}
