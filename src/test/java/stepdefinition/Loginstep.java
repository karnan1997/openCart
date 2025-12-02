package stepdefinition;



import static org.testng.Assert.assertTrue;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

//import com.aventstack.extentreports.util.Assert;
import org.testng.Assert;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import utility.Drivermanager;

public class Loginstep {
	private final WebDriver driver=Drivermanager.getDriver();
	private final WebDriverWait wait =new WebDriverWait(driver,Duration.ofSeconds(30));
	@Given("Opencart site is opened")
	public void opencart_site_is_opened() {
	    wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//button[@class='btn btn-primary btn-lg hidden-xs']")));
	}

	@When("I login with {string} and {string}")
	public void i_login_with_and(String mail, String pass) {
	    wait.until(ExpectedConditions.visibilityOfElementLocated(By.name("email")));
	    driver.findElement(By.name("email")).sendKeys(mail);
	    driver.findElement(By.name("password")).sendKeys(pass);
	    driver.findElement(By.xpath("//button[@class='btn btn-primary btn-lg hidden-xs']")).click();
	}

	@Then("Login should be {string}")
	public void login_should_be(String res) {
		if("success".equalsIgnoreCase(res)) {

	    	Assert.assertTrue(wait.until(ExpectedConditions.visibilityOfElementLocated(By.linkText("Account Details"))).isDisplayed());
	    }
	    else {
	    	
	    }
	}
}
