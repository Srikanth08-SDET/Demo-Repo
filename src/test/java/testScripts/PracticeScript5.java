package testScripts;

import org.openqa.selenium.By;
import org.openqa.selenium.chrome.ChromeDriver;

public class PracticeScript5 {

	public static void main(String[] args) throws Exception {
		// TODO Auto-generated method stub
		
		
	//	getWindowHandle() method it will give every session/time different id like otp. 
		
		ChromeDriver driver = new ChromeDriver ();
		driver.get("https://admin-demo.nopcommerce.com/login?ReturnUrl=%2Fadmin%2F");
		Thread.sleep(3000);
		String LoginPageId = driver.getWindowHandle();
		driver.findElement(By.tagName("button")).click();
		Thread.sleep(3000);
		String dashBoardId = driver.getWindowHandle();
		System.out.println("current page id :" +LoginPageId);
		System.out.println("dash board id :" +dashBoardId);
		Thread.sleep(2000);
		driver.quit();
		
		

	}

}
