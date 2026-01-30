package Stepdefinition;


import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

public class googlesearch {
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

   @When("user enters a test in search box")
    public void user_enters_a_test_in_search() throws InterruptedException {
    driver.findElement(By.name("q")).sendKeys("india");
     Thread.sleep(2000);
     driver.findElement(By.name("q")).sendKeys(Keys.ENTER);
     Thread.sleep(2000);
    // Write code here that turns the phrase above into concrete actions
    //throw new io.cucumber.java.PendingException();
}

    @Then("user is navigated to search results")
    public void user_is_navigated_to_search_results() {
	driver.quit();
    // Write code here that turns the phrase above into concrete actions
    //throw new io.cucumber.java.PendingException();
}


}
	