package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

public class Practice {

	WebDriver driver;
	
	By practice_menu= By.xpath("//a[text()='Practice']");
	By testexception= By.xpath("//a[text()='Test Exceptions']");
	By testexceptions_page_title= By.xpath("//h2[text()='Test Exceptions']");
	By btn_add= By.xpath("//button[@id='add_btn']");
	By new_row= By.xpath("//div[@id='row2']");
	By enter_text= By.xpath("//div[@id='row2']//input[@type='text']");
	By btn_save= By.xpath("//div[@id='row2']//button[@id='save_btn']");
	By edit_btn= By.xpath("//div[@id='row2']//button[@id='edit_btn']");
	By confirmation_text= By.xpath("//div[@id='confirmation']");
	By remove_btn= By.xpath("//button[@id='remove_btn']");

	

	
	public Practice(WebDriver driver){
		this.driver=driver;
	}
	
	public void selectPracticeMenu() {
		driver.findElement(practice_menu).click();
	}
	
	public void TestExceptionPage() {
		driver.findElement(testexception).click();
	}
	
	public void testExceptionsPageTitle() {
		driver.findElement(testexceptions_page_title).isDisplayed();
	}
	
	public void editButton() {
		driver.findElement(edit_btn).click();
	}
	
	public void enterText(String text) {
		driver.findElement(enter_text).sendKeys(text);
	}
	
	public void clickSaveButton() {
		driver.findElement(btn_save).click();
	}
	
	public void addButton() {
		driver.findElement(btn_add).click();
	}
	
	public void newRow() {
		driver.findElement(new_row).isDisplayed();
	}
	
	public void confirmationText() {
		WebElement popupElement = driver.findElement(confirmation_text);
        String popupText = popupElement.getText();
        System.out.println("confirmation text: " + popupText);
		
//		String confirmText=driver.findElement().getText();
//		return confirmText;
	}
	
	public void removeButton() {
		driver.findElement(remove_btn).click();
	}
	
	
}
