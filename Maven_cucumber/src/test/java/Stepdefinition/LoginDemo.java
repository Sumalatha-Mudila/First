package Stepdefinition;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

public class LoginDemo {
	WebDriver driver;
    @Given("browser is open")
    public void browser_is_open() {
	 driver=new ChromeDriver();
	 driver.manage().window().maximize();
   // Write code here that turns the phrase above into concrete actions
   //throw new io.cucumber.java.PendingException();
}

   @Given("user is on google search page")
   public void user_is_on_google_search_page() {
	driver.get("https://www.google.com");
   // Write code here that turns the phrase above into concrete actions
   //throw new io.cucumber.java.PendingException();
}
   @When("user enters locked_out_user and secret_sauce")
public void user_enters_locked_out_user_and_secret_sauce() {
    // Write code here that turns the phrase above into concrete actions
    throw new io.cucumber.java.PendingException();
}

@When("user clicks on login")
public void user_clicks_on_login() {
    // Write code here that turns the phrase above into concrete actions
    throw new io.cucumber.java.PendingException();
}

@Then("user is navigated to home page")
public void user_is_navigated_to_home_page() {
    // Write code here that turns the phrase above into concrete actions
    throw new io.cucumber.java.PendingException();
}

@When("user enters Suma and {int}")
public void user_enters_suma_and(Integer int1) {
    // Write code here that turns the phrase above into concrete actions
    throw new io.cucumber.java.PendingException();
}

}
