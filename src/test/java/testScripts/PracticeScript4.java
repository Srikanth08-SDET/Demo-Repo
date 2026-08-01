package testScripts;

import org.openqa.selenium.By;
import org.openqa.selenium.firefox.FirefoxDriver;

public class PracticeScript4 {

	public static void main(String[] args) throws Exception {
		// TODO Auto-generated method stub
		
//		
//		getPageSource()
//		getCurrentUrl();
//		getTitle();
		
		
		FirefoxDriver driver = new FirefoxDriver ();
		driver.get("https://admin-demo.nopcommerce.com/login?ReturnUrl=%2Fadmin%2F");
		
		Thread.sleep(5000);
		String pagesource = driver.getPageSource();
		
		driver.findElement(By.tagName("button")).click();
		
		Thread.sleep(3000);
		String url = driver.getCurrentUrl();
		String pagename = driver.getTitle();
		
		
		System.out.println("launch page source code :" +pagesource);
		System.out.println("current url :" +url);
		System.out.println("page title :" +pagename);
		
		driver.quit();
		
	//	console lo space kuda konchame vuntundi. 
//		login taruvata page source display cheyyali ante remaining (current url & page title) overlap avutundi.. so launch page ni
//		maatrame source page display chestunnam.

	}

}
