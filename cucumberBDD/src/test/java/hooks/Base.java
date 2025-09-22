package hooks;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import io.cucumber.java.After;
import io.cucumber.java.Before;
import io.github.bonigarcia.wdm.WebDriverManager;

public class Base {
	
	 
	 public static WebDriver driver;
     
     
     @Before
	public void setup() {
    	    
		 WebDriverManager.chromedriver().setup();
		 driver = new ChromeDriver();
	     driver.manage().window().maximize();
	     System.out.println("Browser is started");
	     driver.get("https://practicetestautomation.com");
	     
	     
	}
	
	@After
	public void teardown() {
		  driver.quit();
		  System.out.println("Browser is closed");
		
	}
	
	
}
