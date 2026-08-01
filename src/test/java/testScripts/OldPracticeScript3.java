package testScripts;

import org.openqa.selenium.chrome.ChromeDriver;

public class OldPracticeScript3 {

	public static void main(String[] args) throws Exception {
		
		ChromeDriver driver = new ChromeDriver ();
		driver.get("https://admin-demo.nopcommerce.com/login?ReturnUrl=%2Fadmin%2F");
		driver.manage().window().maximize();
		Thread.sleep(5000);
		driver.quit();
				

	}

}
