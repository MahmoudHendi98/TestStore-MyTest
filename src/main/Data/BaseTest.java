package main.Data;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.testng.annotations.BeforeMethod;
import java.time.Duration;


//import org.testng.annotations.AfterMethod;
//import jdk.jfr.Enabled;




/**
 * Handles browser setup and teardown.
 */

public class BaseTest {
	
	protected WebDriver driver;
	private final String BASE_URL = "https://automationteststore.com/";
	
	@BeforeMethod
    public void setup() {
        driver = new EdgeDriver();
        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
        driver.get(BASE_URL);
    }
	
	/*
	 * @AfterMethod public void tearDown() { if (driver != null) { driver.quit(); }
	 * }
	 */
}
	

