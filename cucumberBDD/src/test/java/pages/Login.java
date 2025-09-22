package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;


public class Login {

	 WebDriver driver;
	
	By practice_menu= By.xpath("//a[text()='Practice']");
	By testloginpage= By.xpath("//a[text()='Test Login Page']");
	By textbox_username= By.xpath("//input[@id='username']");
	By textbox_password= By.xpath("//input[@id='password']");
	By btn_submit= By.xpath("//button[@id='submit']");
	By login_msg= By.xpath("//p[@class='has-text-align-center']/strong");
	
	public Login(WebDriver driver){
		this.driver=driver;
	}
	
	public void selectPracticeMenu() {
		driver.findElement(practice_menu).click();
	}
	
	public void TestLoginPage() {
		driver.findElement(testloginpage).click();
	}
	
	public void enterUsername(String username) {
		driver.findElement(textbox_username).sendKeys(username);
	}
	
	public void enterPassword(String password) {
		driver.findElement(textbox_password).sendKeys(password);
	}
	
	public void submit() {
		driver.findElement(btn_submit).click();
	}
	
	public void loginMsg() {
		driver.findElement(login_msg).isDisplayed();
		
	}
	
}
