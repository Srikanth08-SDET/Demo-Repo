package ncPages;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

//Rule 1
public class CommonUtility {

	WebDriver driver;
	
	//Rule 2
	
	By ncCatalog = By.xpath("(//p[contains(text(),'Catalog')])[1]");
	By ncProducts = By.xpath("(//p[contains(text(),'Products')])[1]");
	By ncLogOut = By.linkText("Logout");
	
	//Rule 3
	
	public void clickOnCatalog() {
		
		driver.findElement(ncCatalog).click();
		
	}
	
	public void clickOnProducts() {
		
		driver.findElement(ncProducts).click();
	}
	
	public void clickOnLogout() {
		
		driver.findElement(ncLogOut).click();
	}
	
	//DEENIKI VARIABLE YEM LEDU KAABATTI DIRECT GA METHOD RAASTUNNAM.
	public void openNCLoginPage() {
		
		driver.get("https://admin-demo.nopcommerce.com/login?ReturnUrl=%2Fadmin%2F");
	}
	
	//DEENIKI VARIABLE YEM LEDU KAABATTI DIRECT GA METHOD RAASTUNNAM.
	public void maximizeBrowser() {
		
		driver.manage().window().maximize();
	}
	
	//DEENIKI VARIABLE YEM LEDU KAABATTI DIRECT GA METHOD RAASTUNNAM.
	public void addSynch() {
		
		driver.manage().timeouts().pageLoadTimeout(Duration.ofSeconds(30));
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));
		
	}
	
	//DEENIKI VARIABLE YEM LEDU KAABATTI DIRECT GA METHOD RAASTUNNAM. 
	//BROWSER CLOSE/QUIT KI PROFESSIONAL GA TEARDOWN ANI RAASTHAM
	public void tearDown() {
		driver.quit();
	}
	
	public CommonUtility(WebDriver d) {
		this.driver = d;
		
	}
}
