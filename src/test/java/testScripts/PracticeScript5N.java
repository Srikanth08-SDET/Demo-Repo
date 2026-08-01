package testScripts;

import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.chrome.ChromeDriver;

public class PracticeScript5N {

	public static void main(String[] args) throws Exception {
		// TODO Auto-generated method stub
		
		
		
//		getWindowHandles() method
		
		
		ChromeDriver driver = new ChromeDriver ();
		driver.manage().window().maximize();
		driver.get("https://admin-demo.nopcommerce.com/login?ReturnUrl=%2Fadmin%2F");
		
		Thread.sleep(3000);
		
		String firstWindowID = driver.getWindowHandle();
		
		System.out.println("Before Login Window ID :" + firstWindowID);
		
		Thread.sleep(3000);
		
		driver.findElement(By.tagName("button")).click();
		
		Thread.sleep(3000);
		
		driver.findElement(By.xpath("//p[contains(text(),'Help')]")).click();
		
		Thread.sleep(3000);
		
		driver.findElement(By.xpath("//p[contains(text(),'Training')]")).click();
		
		Thread.sleep(3000);
		
		driver.findElement(By.xpath("//p[contains(text(),'Document')]")).click();
		
		Thread.sleep(3000);
		
		Set<String> allIds = driver.getWindowHandles();
		
//		Set we need to import as it is from Java.Util 
//		In List<WebElement> we can store duplicate values, like based upon same locator we find 3 elements, but here we can' store duplicate values,
//		So here we are using Set<String> for unique values we will use Set. no duplicate values.
		
		System.out.println("All windows IDs :" + allIds);
		
		driver.quit();
		
		
		
		
		

	}

}
