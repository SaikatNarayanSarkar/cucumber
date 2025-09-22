package stepDefinitions;

import hooks.Base;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import pages.Practice;

public class PracticeSteps {

	Base base=new Base();
    Practice practice;
	
    //Scenario: Check Test Exception
	@Given("user is on practice page")
	public void user_is_on_practice_page() {
		base.setup();
		practice=new Practice(Base.driver);
		practice.selectPracticeMenu();
		System.out.println(" User is on Practice test");
	}

	@When("user click on test exceptions")
	public void user_click_on_test_exceptions() {
	    practice.TestExceptionPage();
		System.out.println("User click on test exceptions");
	}

	@Then("user should be on test exception page")
	public void user_should_be_on_test_exception_page() {
		practice.testExceptionsPageTitle();
	    System.out.println("User is on test exception page"); 	
	}

	//Scenario: Check Add button
	@When("user click on add button")
	public void user_click_on_add_button() throws InterruptedException {
		practice=new Practice(Base.driver);
		Thread.sleep(3000);
	    practice.addButton();
	    System.out.println("User click on add button");
	}

	@Then("a new row should open")
	public void a_new_row_should_open() throws InterruptedException {
		Thread.sleep(8000);
		practice.newRow();
	    System.out.println("A new row is opened");
	}

	@Then("row was added popup will show")
	public void row_was_added_popup_will_show() throws InterruptedException {
		Thread.sleep(2000);
		practice.confirmationText();
	    System.out.println("Row was added popup is shown");
	}

	//Scenario: Check Save/Edit button
	@When("user enter text on the new row")
	public void user_enter_text_on_the_new_row() throws InterruptedException {
		practice=new Practice(Base.driver);
		Thread.sleep(2000);
		   practice.enterText("Test");
		   System.out.println("User enter text on the new row");
	}

	@When("click on the save button")
	public void click_on_the_save_button() throws InterruptedException {
		Thread.sleep(2000);
	  practice.clickSaveButton();
	  System.out.println("User click on the save button");
	}

	@Then("row was saved popup will show")
	public void row_was_saved_popup_will_show() throws InterruptedException {
		Thread.sleep(2000);
	    practice.confirmationText();
	   System.out.println("Row was saved popup is shown");
	}

	@Then("edit button should show")
	public void edit_button_should_show() {
		System.out.println("Edit button is shown");
	}
	
	@Then("click on edit button")
	public void click_on_edit_button() throws InterruptedException {
		Thread.sleep(2000);
		practice.editButton();
		System.out.println("Click on Edit button");
	}
	
	@Then("user should be able to edit the text")
	public void user_should_be_able_to_edit_the_text() throws InterruptedException {
		Thread.sleep(2000);
		practice.enterText("Saikat");
	}

	//Scenario: Check Remove button
	@When("user click on remove button")
	public void user_click_on_remove_button() {
	   practice=new Practice(Base.driver);
	   practice.removeButton();
	   System.out.println("User click on remove button");
	}

	@Then("row should be removed")
	public void row_should_be_removed() {
		practice.newRow();
		System.out.println("Row is removed");
	}

	@Then("row was removed popup will show")
	public void row_was_removed_popup_will_show() {
		practice.confirmationText();
	    System.out.println("Row was removed popup is shown");
		 Base.driver.quit();
	}

}
