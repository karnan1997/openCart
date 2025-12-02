package stepdefinition;

import java.sql.DriverManager;

import org.openqa.selenium.WebDriver;

import io.cucumber.java.After;
import io.cucumber.java.Before;
import utility.Drivermanager;

public class Hooks {
	@Before
	public void start() {
		
		WebDriver driver=Drivermanager.getDriver();
		driver.get("https://www.opencart.com/index.php?route=account/login");
	}
	@After 
	public void tearDown() {
		
		Drivermanager.closeDriver();
	}
}


