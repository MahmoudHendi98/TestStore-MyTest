package main.Pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.Select;

/**
 * HomePage class handles actions on the main page and signup form.
 */
public class HomePage {
	
	 private WebDriver driver;
	 
	 	//Constructor Injection
	    public HomePage(WebDriver driver) {
	        this.driver = driver;
	    }

	    // ===== Locators =====
	    private By loginRegisterLink = By.linkText("Login or register");
	    private By continueButton = By.xpath("//button[@title='Continue']");

	    // Signup Form Locators
	    private By firstNameField = By.id("AccountFrm_firstname");
	    private By lastNameField = By.id("AccountFrm_lastname");
	    private By emailField = By.id("AccountFrm_email");
	    private By addressField = By.id("AccountFrm_address_1");
	    private By countryDropdown = By.id("AccountFrm_country_id");
	    private By stateDropdown = By.id("AccountFrm_zone_id");
	    private By cityField = By.id("AccountFrm_city");
	    private By postalField = By.id("AccountFrm_postcode");
	    private By loginNameField = By.id("AccountFrm_loginname");
	    private By passwordField = By.id("AccountFrm_password");
	    private By confirmPasswordField = By.id("AccountFrm_confirm");
	    private By termsCheckbox = By.id("AccountFrm_agree");
	    private By signupButton = By.cssSelector(".btn.btn-orange.pull-right.lock-on-click");

	    // ===== Actions =====

		
		  public void openSignupPage() { driver.findElement(loginRegisterLink).click();
		  driver.findElement(continueButton).click(); }
		 
	    
		/*
		 * public void openSignupPage() {
		 * 
		 * WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
		 * 
		 * WebElement link =
		 * wait.until(ExpectedConditions.elementToBeClickable(loginRegisterLink));
		 * link.click();
		 * 
		 * WebElement continueBtn =
		 * wait.until(ExpectedConditions.elementToBeClickable(continueButton));
		 * continueBtn.click(); }
		 */
	    public void registerUser(String firstName, String lastName, String email, String loginName, String password) throws InterruptedException {
	        driver.findElement(firstNameField).sendKeys(firstName);
	        driver.findElement(lastNameField).sendKeys(lastName);
	        driver.findElement(emailField).sendKeys(email);
	        driver.findElement(addressField).sendKeys("Amman");

	        // Select country
	        Select country = new Select(driver.findElement(countryDropdown));
	        country.selectByValue("108");
	        Thread.sleep(5000);
	        // Select random state
	        Select state = new Select(driver.findElement(stateDropdown));
	        int randomIndex = 1 + new java.util.Random().nextInt(state.getOptions().size() - 1);
	        state.selectByIndex(randomIndex);

	        driver.findElement(cityField).sendKeys("RandomCity");
	        driver.findElement(postalField).sendKeys("11118");
	        driver.findElement(loginNameField).sendKeys(loginName);
	        driver.findElement(passwordField).sendKeys(password);
	        driver.findElement(confirmPasswordField).sendKeys(password);

	        driver.findElement(termsCheckbox).click();
	        driver.findElement(signupButton).click();
	    }

}
