package dwsPages;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class DWS_CommonUtilities {
	
	WebDriver driver;
	
	By dwsComputers = By.linkText("Computers");
	
	By dwsLogOut = By.linkText("Log out");
	
	public void clickOnComputers() {
		
		driver.findElement(dwsComputers).click();
		
	}
	
	public void clickOnLogOut() {
		
		driver.findElement(dwsLogOut).click();
		
	}
	
	public void openDWSPage() {
		
		driver.get("https://demowebshop.tricentis.com/");
		
	}
	
	public void browserMaximize() {
		
		driver.manage().window().maximize();
	}

	public void addSynch() {
		
		driver.manage().timeouts().pageLoadTimeout(Duration.ofSeconds(30));
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));
		
	}
	
	public void tearDown() {
		
		driver.quit();
	}
	
	public DWS_CommonUtilities(WebDriver d) {
		
		this.driver = d;
		
	}
	
}
