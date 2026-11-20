package stepDefinitions;

import java.time.Duration;
import java.util.List;
import java.util.Map;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import io.cucumber.datatable.DataTable;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.When;

public class DataTableWithHeaderDef {

	WebDriver driver;

	@Given("^Go to login page$")
	public void go_to_login_page() throws Throwable {
		driver = new ChromeDriver();
		driver.get("https://opensource-demo.orangehrmlive.com");
	}

	@When("^enter the below credentials$")
	public void enter_the_below_credentials(DataTable dataTable) throws Throwable {
		// Write code here that turns the phrase above into concrete actions
		// For automatic transformation, change DataTable to one of
		// List<YourType>, List<List<E>>, List<Map<K,V>> or Map<K,V>.
		// E,K,V must be a scalar (String, Integer, Date, enum etc)
		
		 List<Map<String, String>> data = dataTable.asMaps(String.class, String.class);
		    for(Map<String, String> row : data){
		        System.out.println("Username: " + row.get("username") + ", Password: " + row.get("password"));
		    }
		   
		List<Map<String, String>> keyValuePair = dataTable.asMaps(String.class, String.class);

		String userName = keyValuePair.get(0).get("UserName");
		String passWord = keyValuePair.get(0).get("Password");

		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(300));
		driver.findElement(By.xpath("//input[contains(@placeholder,'Username')]")).sendKeys(userName);
		driver.findElement(By.xpath("//input[@name='password']")).sendKeys(passWord);
	}

	@When("^click login button$")
	public void click_login_button() throws Throwable {
		driver.findElement(By.xpath("//button[@type='submit'][contains(.,'Login')]")).click();

		driver.quit();
	}

}
