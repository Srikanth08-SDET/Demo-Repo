package testScripts;

import org.openqa.selenium.By;
import org.openqa.selenium.chrome.ChromeDriver;

public class PracticeScript7 {

	/**
	 * @param args
	 * @throws Exception
	 */
	public static void main(String[] args) throws Exception {
		// TODO Auto-generated method stub

				
//		quit() & close() methods
//		ALWAYS BETTER TO USE QUIT() ONLY, IT WILL CLOSE ALL OPENED BROWSERS
//		but if we use close(); it will close only one browser fromw which SWD is working or on available. 
		
		
		ChromeDriver driver = new ChromeDriver ();
		
		driver.manage().window().maximize();
		driver.get("https://admin-demo.nopcommerce.com/login?ReturnUrl=%2Fadmin%2F");
		
		
		Thread.sleep(2000);
		
		driver.findElement(By.tagName("button")).click();
		
		Thread.sleep(2000);
		
		driver.findElement(By.xpath("//p[contains(text(),'Help')]")).click();
		
		Thread.sleep(2000);
		
		driver.findElement(By.xpath("//p[contains(text(),'Training')]")).click();
		
		Thread.sleep(2000);
		
		driver.findElement(By.xpath("//p[contains(text(),'Document')]")).click();
		
		Thread.sleep(2000);
		
		driver.findElement(By.xpath("//p[contains(text(),'Community')]")).click();
		
		Thread.sleep(2000);
		
		driver.findElement(By.xpath("//p[contains(text(),'Community')]")).click();
		
		Thread.sleep(2000);
		
		driver.findElement(By.xpath("//p[contains(text(),'Premium')]")).click();
		
		Thread.sleep(2000);
		
//		giving close method now, then it will close only first browser
		
//		driver.close();
		
//		BUT IF WE GIVE QUIT METHOD THEN IT WILL CLOSE ALL THE OPENED BROWSERS
		
		driver.quit();
		
		
	}

}
