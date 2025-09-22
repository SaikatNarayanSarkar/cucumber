package stepDefinitions;

import org.openqa.selenium.WebDriver;

import hooks.Base;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import pages.Login;

import static hooks.Base.driver;

public class LoginSteps {

	 
    Base base=new Base();
    Login login;
	
	@Given("User is on login page")
	public void user_is_on_login_page() {
		System.out.println("Login test: ");
		base.setup();
		login=new Login(driver);
		login.selectPracticeMenu();
		login.TestLoginPage();
	}

	@When("User enters valid {string} and {string}")
	public void user_enters_valid_and(String uname, String pass) {
		System.out.println("Enters username and password");
		login=new Login(driver);
		login.enterUsername(uname);
		login.enterPassword(pass);
		
	}

	@And("Click on login button")
	public void click_on_login_button() {
		System.out.println("user click on login button");
		login.submit();
		
	}

	@Then("User should be redirected to the homepage")
	public void user_should_be_redirected_to_the_homepage() {
	    login.loginMsg();
	    driver.quit();
		
	}
}
