package stepDefinitions;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import io.cucumber.datatable.DataTable;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.When;

public class DataTableWithoutHeaderDef {

	WebDriver driver;

	@Given("^You are on the login page$")
	public void you_are_on_the_login_page() throws Throwable {
		driver = new ChromeDriver();
		driver.get("https://opensource-demo.orangehrmlive.com");
	}

	@When("^You enter the below credentials$")
	public void you_enter_the_below_credentials(DataTable dataTable) throws Throwable {

		List<List<String>> credentials = dataTable.asLists(String.class);
		String userName = credentials.get(0).get(0);
		String password = credentials.get(0).get(1);

		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(300));
		driver.findElement(By.xpath("//input[contains(@placeholder,'Username')]")).sendKeys(userName);
		driver.findElement(By.xpath("//input[@name='password']")).sendKeys(password);
	}

	@When("^click the login button$")
	public void click_the_login_button() throws Throwable {
		driver.findElement(By.xpath("//button[@type='submit']")).click();

		driver.quit();
	}

}
