package main.Tests;

import org.testng.Assert;
import org.testng.annotations.Test;

import main.Data.BaseTest;
import main.Data.TestData;
import main.Pages.LoginPage;

/*
import main.BaseTest;
import main.LoginPage;
import main.TestData;
*/


/**
 * Account test scenarios.
 */

public class AccountTest extends BaseTest {
	
	@Test
    public void loginTest() {

        String firstName = TestData.getRandomFirstName();
        String lastName = TestData.getRandomLastName();
        String email = TestData.generateEmail(firstName, lastName);

        LoginPage loginPage = new LoginPage(driver);

        loginPage.openLoginPage();
        loginPage.login(email, TestData.PASSWORD);

        Assert.assertTrue(driver.getCurrentUrl().contains("account"),
                "Login failed!");
    }

}
