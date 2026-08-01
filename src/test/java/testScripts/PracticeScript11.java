package testScripts;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class PracticeScript11 {

	public static void main(String[] args) throws Exception {
		// TODO Auto-generated method stub
		
		
		
		WebDriver driver = new ChromeDriver();
		
		Actions action = new Actions(driver);
		
		driver.manage().window().maximize();
		
		driver.get("https://admin-demo.nopcommerce.com/login?ReturnUrl=%2Fadmin%2F");
		
		WebElement dblClick = driver.findElement(By.tagName("strong"));
		
		action.moveToElement(dblClick).perform();
		action.doubleClick().perform();
				
		Thread.sleep(3000);
		
		driver.findElement(By.tagName("button")).click();
		
		Thread.sleep(3000);
		
		
		
//		Action class ni import chesukunnam
		
		WebElement sideBar = driver.findElement(By.id("nopSideBarPusher"));
		
		Thread.sleep(3000);
		
		action.moveToElement(sideBar).perform();
		
		Thread.sleep(2000);
		
		action.contextClick().perform();
		
		Thread.sleep(2000);
		
		driver.quit();
		

	}

}
