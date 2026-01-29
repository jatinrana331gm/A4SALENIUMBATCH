package com.LearningBasicsAssignments;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Assignment2 {

    public static void main(String[] args) {
        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.get("https: demowebshop.tricentis.com/");

        WebElement registerButton = driver.findElement(By.className("ico-register"));
        registerButton.click();

        String titleN = driver.getTitle();
        System.out.println(titleN);

        if (titleN.equals("Demo Web Shop. Register")) {
            System.out.println("successfully page openend");

            WebElement genderradioButton = driver.findElement(By.id("gender-male"));
            genderradioButton.click();

            WebElement firstname = driver.findElement(By.id("FirstName"));
            firstname.sendKeys("ramu");

            WebElement lastname = driver.findElement(By.id("LastName"));
            lastname.sendKeys("sharmai");

            WebElement email = driver.findElement(By.id("Email"));
            email.sendKeys("ramsharma123445@gmail.com");

            WebElement password = driver.findElement(By.id("Password"));
            password.sendKeys("ramsharma233345");

            WebElement conformpassword = driver.findElement(By.id("ConfirmPassword"));
            conformpassword.sendKeys("ramsharma233345");

            if (password.equals(conformpassword)) {
                System.out.println("password is correct");
            }

            WebElement registerclick = driver.findElement(By.id("register-button"));
            registerclick.click();
        } else {
            System.out.println("not successfully page openend");
        }

        driver.quit();

    }
}
