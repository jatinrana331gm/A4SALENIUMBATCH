package com.LearningBasics;
import java.util.Scanner;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;

public class Assignment1 {
    public static void main(String[] args) {

    	System.out.println();
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter browser:");
        String browser=sc.nextLine();

        switch (browser) {
            case "chrome":
            	ChromeDriver  driver = new ChromeDriver();
                break;

            case "edge":
            EdgeDriver    driver1 = new EdgeDriver();
                break;

            case "firefox":
            	FirefoxDriver  driver2 = new FirefoxDriver();
                break;

            default:
                System.out.println("Invalid browser");
        }

    }	
	}

