package dwsPages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class DWS_LoginPage {
	
	WebDriver driver;
	
	By loginLink = By.xpath("//a[contains(text(),'Log in')]");
	By email = By.id("Email");
	By password = By.id("Password");
	By loginBtn = By.xpath("//input[@class='button-1 login-button' and @value='Log in']");
	
	public void clickOnLoginLin() {
		
		driver.findElement(loginLink).click();
		
	}
	
	public void enterEmail() {
		
		driver.findElement(email).click();
		driver.findElement(email).sendKeys("ashwineesrikanth@gmail.com");
	}
	
	public void enterPassWord() {
		
		driver.findElement(password).click();
		driver.findElement(password).sendKeys("Sri@tosca1");
		
	}

	public void clickOnLoginBtn() {
		
		driver.findElement(loginBtn).click();
	}
	
	public DWS_LoginPage(WebDriver d) {
		this.driver = d;
	}
}


