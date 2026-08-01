package dwsPages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class DWS_DesktopPage {
	
	WebDriver driver;
	
	By desktops = By.xpath("(//a[contains(text(),'Desktop')])[3]");
	
	By addToCart = By.xpath("//input[@type='button' and @value='Add to cart' and contains(@onclick,\"/addproducttocart/catalog/72/1/1\")]");
	
		
	public void clickOnDesktops() {
		
		driver.findElement(desktops).click();
				
	}
	
	public void clickOnAddToCart() {
		
		driver.findElement(addToCart).click();
	}
	
	public DWS_DesktopPage(WebDriver d) {
		
		this.driver = d;
	}

}
