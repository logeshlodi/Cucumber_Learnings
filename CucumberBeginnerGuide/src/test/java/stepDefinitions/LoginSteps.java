package stepDefinitions;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import junit.framework.Assert;

public class LoginSteps {

	WebDriver driver;


	@Given("^user is on login page$")
	public void user_is_on_login_page(){
		driver= new ChromeDriver();
		driver.get("https://opensource-demo.orangehrmlive.com");
	}

	@When("^the user enters the valid username and password$")
	public void the_user_enters_the_valid_username_and_password() throws Throwable {	    

		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(300));
		driver.findElement(By.xpath("//input[contains(@placeholder,'Username')]")).sendKeys("Admin");
		driver.findElement(By.xpath("//input[@name='password']")).sendKeys("admin123");

	}

	@When("^click on the login button$")
	public void click_on_the_login_button() throws Throwable {
		driver.findElement(By.xpath("//button[@type='submit'][contains(.,'Login')]")).click(); 
	}

	@Then("^the user should be navigated to home page$")
	public void the_user_should_be_navigated_to_home_page() throws Throwable {
		boolean status=	driver.findElement(By.xpath("//h6[contains(.,'Dashboard')]")).isDisplayed();
		Assert.assertTrue(status);
		
		driver.quit();
	}


}
