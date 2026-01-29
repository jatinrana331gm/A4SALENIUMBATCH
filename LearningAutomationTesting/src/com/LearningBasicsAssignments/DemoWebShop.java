package com.LearningBasicsAssignments;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class DemoWebShop {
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

			if (password.equals(conformpassword))
				System.out.println("password is correct");

			WebElement registerclick = driver.findElement(By.id("register-button"));
			registerclick.click();
		} else {
			System.out.println("not successfully page openend");
		}

		WebElement loginButton = driver.findElement(By.className("ico-login"));
		loginButton.click();

		WebElement email1 = driver.findElement(By.id("Email"));
		email1.sendKeys("ramsharma123445@gmail.com");

		WebElement password1 = driver.findElement(By.id("Password"));
		password1.sendKeys("ramsharma233345");

		WebElement remembermeTick = driver.findElement(By.id("RememberMe"));
		remembermeTick.click();

		WebElement loginClick1 = driver.findElement(By.className("login-button"));
		loginClick1.click();

		WebElement addToCart = driver.findElement(By.className("product-box-add-to-cart-button"));
		addToCart.click();
		driver.get("https: demowebshop.tricentis.com/25-virtual-gift-card");

		WebElement recipientName = driver.findElement(By.id("giftcard_2_RecipientName"));
		recipientName.sendKeys("Ramu Sharma");

		WebElement recipientEmail = driver.findElement(By.id("giftcard_2_RecipientEmail"));
		recipientEmail.sendKeys("ramsharma123445@gmail.com");

		WebElement message = driver.findElement(By.id("giftcard_2_Message"));
		message.sendKeys("Very good");

		WebElement addToCart1 = driver.findElement(By.id("add-to-cart-button-2"));
		addToCart1.click();

		WebElement shoppingcart = driver.findElement(By.className("cart-label"));
		shoppingcart.click();

		WebElement checktick = driver.findElement(By.id("termsofservice"));
		checktick.click();

		WebElement checkout = driver.findElement(By.id("checkout"));
		checkout.click();

// 		  checkout form
		WebElement company = driver.findElement(By.id("BillingNewAddress_Company"));
		company.clear();
		company.sendKeys("Qspiders Gurugram");

		WebElement country = driver.findElement(By.id("BillingNewAddress_CountryId"));
		country.click();

// 		  new topic select  from dropdown 
		Select select = new Select(country);
		select.selectByVisibleText("India");

		WebElement city = driver.findElement(By.id("BillingNewAddress_City"));
		city.sendKeys("Sonipat");

// 		 trick reuse
		String address = "Kharkhoda, Sonipat, Haryana - 131402";
		WebElement Address1 = driver.findElement(By.id("BillingNewAddress_Address1"));
		Address1.sendKeys(address);

		WebElement Address2 = driver.findElement(By.id("BillingNewAddress_Address2"));
		Address2.sendKeys(address);

		WebElement zippostal = driver.findElement(By.id("BillingNewAddress_ZipPostalCode"));
		zippostal.sendKeys("131402");

		WebElement phoneno = driver.findElement(By.id("BillingNewAddress_PhoneNumber"));
		phoneno.sendKeys("1234567890");

		WebElement faxno = driver.findElement(By.id("BillingNewAddress_FaxNumber"));
		faxno.sendKeys("2343434");

		WebElement continueButton = driver.findElement(By.className("new-address-next-step-button"));
		continueButton.click();

// 		  next page

		WebElement continue2 = driver.findElement(By.xpath(" input[@value='Continue']"));
		continue2.click();

		driver.quit();

	}
}
