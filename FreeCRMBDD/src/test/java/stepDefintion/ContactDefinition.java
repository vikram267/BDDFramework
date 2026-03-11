package stepDefintion;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.testng.Assert;

import Base.DriverFactory;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

public class ContactDefinition {
	 WebDriver driver; 
	 
	@Given("user is already on home page")
	public void user_is_already_on_contact_page() {
		 driver = DriverFactory.getDriver();
		 WebElement homeicon = driver.findElement(By.xpath("//a[contains(@href,'home')]"));
		 Assert.assertTrue(driver.getCurrentUrl().contains("home"));
		 Assert.assertTrue(homeicon.isDisplayed());
		
	}

	@When("user clicks the contact add icon")
	public void user_clicks_the_contact_add_icon() {
		Actions act = new Actions(driver);
		WebElement contacticon = driver.findElement(By.xpath("//a[@href='/contacts']"));
		act.moveToElement(contacticon).perform();
		driver.findElement(By.xpath("//span[normalize-space()='Contacts'] /ancestor::a /following-sibling::button [.//i[contains(@class,'plus')]]")).click();
		
	}

	@Then("create contact page should display")
	public void create_contact_page_should_display() {
	   WebElement newcontactpagetitle = driver.findElement(By.xpath("//span[normalize-space()='Create New Contact']"));
	   String actualcontactpagetitle = newcontactpagetitle.getText();
	   Assert.assertTrue(
			    actualcontactpagetitle.contains("Create New Contact"),
			    "Create Contact page title is not displayed correctly"
			);
	}

	@When("user enters contact details {string} {string} {string} {string} {string} {string}")
	public void user_enters_contact_details(String firstname,
	                                        String lastname,
	                                        String status,
	                                        String day,
	                                        String month,
	                                        String year) {

	  driver.findElement(By.name("first_name")).sendKeys(firstname);
	  driver.findElement(By.name("last_name")).sendKeys(lastname);
	  driver.findElement(By.xpath("//div[@name='status' and @role='listbox']")).click();
	  List<WebElement> listbox = driver.findElements(By.xpath("//div[@class='visible menu transition']//div[@name='status']"));
	  for(WebElement list:listbox) {
		  if(list.getText().equalsIgnoreCase(status)) {
			  list.click();
		  }}
	  driver.findElement(By.name("day")).sendKeys(day);
	  driver.findElement(By.name("month")).click();
	  List<WebElement> monthlist = driver.findElements(By.xpath("//div[@class='visible menu transition']//div"));
	  for(WebElement months:monthlist) {
		  if(months.getText().equalsIgnoreCase(month)) {
			  months.click();
		  }}
	  driver.findElement(By.name("year")).sendKeys(year);
	}

	@When("user clicks on save button")
	public void user_clicks_on_save_button() {
	   driver.findElement(By.xpath("//button[normalize-space()='Save']")).click();
	}

	@Then("contact should be created successfully")
	public void contact_should_be_created_successfully() {
	  
	}

	
}
