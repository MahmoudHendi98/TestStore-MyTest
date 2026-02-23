package main.Tests;

import org.testng.Assert;
import org.testng.annotations.Test;

import main.Data.BaseTest;
import main.Pages.HomePage;
import main.RegisterFromDataBase.UserModel;
import main.RegisterFromDataBase.UserRepository;

public class RegisterFromDataBaceTest extends BaseTest {

    @Test
    public void registerNewUserFromClassicModelsDatabase() throws Exception {

        UserModel user = UserRepository.getUserFromClassicModels();
        Assert.assertNotNull(user, "No data returned from classicmodels!");

        HomePage homePage = new HomePage(driver);
        homePage.openSignupPage();

        homePage.registerUser(
                user.getFirstName(),
                user.getLastName(),
                user.getEmail(),
                user.getLoginName(),
                user.getPassword()
        );

        Assert.assertTrue(driver.getCurrentUrl().contains("success"),
                "Register failed! Current URL: " + driver.getCurrentUrl());
    }
}