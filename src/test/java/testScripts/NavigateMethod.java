package testScripts;

import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.devtools.v120.page.Page;

public class NavigateMethod {

	public static void main(String[] args) throws Exception {
		// TODO Auto-generated method stub
		
		ChromeDriver driver = new ChromeDriver ();
		driver.manage().window().maximize();
		driver.navigate().to("https://admin-demo.nopcommerce.com/login?ReturnUrl=%2Fadmin%2F");
		Thread.sleep(3000);
//		driver.get("https://admin-demo.nopcommerce.com/login?ReturnUrl=%2Fadmin%2F");
//		driver.quit();
		
//		If we use driver.navigate().to(null) method that willn't wait, sync until pageload and it will perform the next step
//		but, if we use driver.get(null) method then it will sync and wait to load complete Page.
//		So better to use GET METHOD ONLY.

		driver.navigate().back();
		Thread.sleep(3000);
		driver.navigate().forward();
		Thread.sleep(3000);
		driver.navigate().refresh();
		Thread.sleep(3000);
		driver.quit();
		
		
	}

}
