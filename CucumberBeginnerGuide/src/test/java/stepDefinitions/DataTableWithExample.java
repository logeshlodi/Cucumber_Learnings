package stepDefinitions;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.When;

public class DataTableWithExample {

	WebDriver driver;

	@Given("^Proceed to login page$")
	public void proceed_to_login_page() throws Throwable {
		driver = new ChromeDriver();
		driver.get("https://opensource-demo.orangehrmlive.com");
	}

	@When("^user enters \"([^\"]*)\" and password \"([^\"]*)\"$")
	public void user_enters_and_password(String userName, String passWord) throws Throwable {

		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(300));
		driver.findElement(By.xpath("//input[contains(@placeholder,'Username')]")).sendKeys(userName);
		driver.findElement(By.xpath("//input[@name='password']")).sendKeys(passWord);
	}

	@When("^clicked button$")
	public void clicked_button() throws Throwable {
		driver.findElement(By.xpath("//button[@type='submit'][contains(.,'Login')]")).click();

		driver.quit();
	}

}
