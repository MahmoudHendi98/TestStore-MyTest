package main.Tests;

import org.openqa.selenium.By;
import org.testng.Assert;
import org.testng.annotations.Test;

import main.Data.BaseTest;
import main.Data.TestData;
import main.Pages.HomePage;


/*
import main.BaseTest;
import main.HomePage;
import main.TestData;



/**
 * Test class for registering a new user.
 */
public class RegisterTest extends BaseTest {
	
	 @Test
	    public void registerNewUser() throws InterruptedException {

	        // ===== Generate Random User Data =====
	        String firstName = TestData.getRandomFirstName();
	        String lastName = TestData.getRandomLastName();
	        String email = TestData.generateEmail(firstName, lastName);
	        String loginName = firstName + lastName + (int)(Math.random()*10000);
	        String password = TestData.PASSWORD;

	        // ===== Open HomePage & Register =====
	        HomePage homePage = new HomePage(driver); // driver comes from BaseTest
	        homePage.openSignupPage();
	        homePage.registerUser(firstName, lastName, email, loginName, password);

	        // ===== Assertions =====
	        String welcomeText = driver.findElement(By.id("customer_menu_top")).getText();
	        Assert.assertTrue(welcomeText.contains(firstName),
	                "Registration failed - Welcome message not found");

	        Assert.assertTrue(driver.getCurrentUrl().contains("success"),
	                "Registration failed - Success page not loaded");
	    }
	 
	 
	}
