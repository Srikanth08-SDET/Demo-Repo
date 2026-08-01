package testScripts;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class PracticeScript10 {

	public static void main(String[] args) throws Exception {

//		DROP DOWN if It is not DEVELOPED IN SLECT TAG then we can use sendKeys method to select the options in dropdown
		
		WebDriver driver = new ChromeDriver();
		
		driver.manage().window().maximize();
		
		driver.get("https://admin-demo.nopcommerce.com/login?ReturnUrl=%2Fadmin%2F");
		
		Thread.sleep(3000);
		
		driver.findElement(By.tagName("button")).click();
		
		Thread.sleep(3000);
		
		driver.findElement(By.xpath("//p[contains(text(), 'Catalog')][1]")).click();
		
		Thread.sleep(2000);
		
		driver.findElement(By.xpath("//p[contains(text(), 'Products')][1]")).click();
		
		Thread.sleep(2000);
		
				
		WebElement category = driver.findElement(By.id("SearchCategoryId"));
		
		Thread.sleep(3000);
		
		category.click();
		
		Thread.sleep(5000);
		
		category.sendKeys(Keys.DOWN);
		
		Thread.sleep(3000);
		
		category.sendKeys(Keys.DOWN);
		
		Thread.sleep(3000);
		
		category.sendKeys(Keys.DOWN);
		
		Thread.sleep(2000);
		
		category.sendKeys(Keys.ENTER);
		
//		category.sendKeys(Keys.ARROW_DOWN, Keys.ARROW_DOWN, Keys.ARROW_DOWN, Keys.ENTER);
		
		driver.quit();
		
		
		
		
		
		
		
	}

}
