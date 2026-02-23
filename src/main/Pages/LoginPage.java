package main.Pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

/**
 * Page Object for Login page.
 */
public class LoginPage {
	
	private WebDriver driver;

    public LoginPage(WebDriver driver) {
        this.driver = driver;
    }

    private By loginRegisterLink = By.linkText("Login or register");
    private By loginNameField = By.id("loginFrm_loginname");
    private By passwordField = By.id("loginFrm_password");
    private By loginButton = By.xpath("//button[@title='Login']");

    public void openLoginPage() {
        driver.findElement(loginRegisterLink).click();
    }

    public void login(String username, String password) {
        driver.findElement(loginNameField).sendKeys(username);
        driver.findElement(passwordField).sendKeys(password);
        driver.findElement(loginButton).click();
    }
    
    

}


