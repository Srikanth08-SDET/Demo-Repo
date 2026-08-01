package dwsPages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class DWS_UserLoggedInPage {
	
	WebDriver driver;
	
	By userEmail = By.xpath("//a[contains(text(),'gmail.')]"); 
	
	public boolean verifyUserEmail( ) {
		
		boolean val = driver.findElement(userEmail).isDisplayed();
		return val;
		
	}
	
	public DWS_UserLoggedInPage(WebDriver d) {
		
		this.driver = d;
		
	}

}
