package stepDefintion;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import io.github.bonigarcia.wdm.WebDriverManager;
import Base.DriverFactory;

public class LoginStepDefinition {
	WebDriver driver;	
	@Given("user is already on login page")
	public void user_is_already_on_login_page() {
		driver = DriverFactory.getDriver();
		driver.get("https://www.freecrm.com/");
		driver.manage().window().maximize();
		driver.manage().deleteAllCookies();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.manage().timeouts().pageLoadTimeout(Duration.ofSeconds(10));
		driver.findElement(By.xpath("//a[normalize-space()='Log In']")).click();
	}
	@When("user enters {string} and {string}")
	public void user_enters_user_name_and_password(String username,String password) {
		driver.findElement(By.name("email")).sendKeys(username);
		driver.findElement(By.name("password")).sendKeys(password);
	   
	}
	@When("user clicks on the login button")
	public void user_clicks_on_the_login_button() {
	    driver.findElement(By.xpath("//div[contains(@class,'submit button') and normalize-space()='Login']")).click();
	}
	@Then("user is on home page")
	public void user_is_on_home_page() throws InterruptedException {
		WebElement logo = driver.findElement(By.cssSelector("div.header.item"));
		String styleValue = logo.getAttribute("style");
		Assert.assertTrue(styleValue.contains("freecrm-logo.png"),
		        "Logo is not displayed correctly");
	}
}
