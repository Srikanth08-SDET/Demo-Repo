package testScripts;

import org.openqa.selenium.chrome.ChromeDriver;

public class OldTestScript1 {

	public static void main(String[] args) throws Exception {
		
		
		// launch gthe chrome driver
		
		ChromeDriver driver = new ChromeDriver ();
				
		//Open NC login page in opened browser
		
		driver.get("https://admin-demo.nopcommerce.com/login?ReturnUrl=%2Fadmin%2F");
		
		//maximumise the browser
		
		driver.manage().window().maximize();
		
		Thread.sleep(5000);
		//close the opened NC browser
		
		driver.quit();
		
		
	}

}
