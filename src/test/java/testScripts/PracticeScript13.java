package testScripts;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.chrome.ChromeDriver;

public class PracticeScript13 {

	public static void main(String[] args) throws Exception {


		
//		ALERT INTERFACE & SWITCH TO ALERT POP - UPS
		
		ChromeDriver driver = new ChromeDriver();
		
		driver.manage().window().maximize();
		
		driver.get("https://demoqa.com/alerts");
		
		Thread.sleep(5000);
		
		driver.findElement(By.id("alertButton")).click();
		
		Thread.sleep(3000);
		
		Alert popUp = driver.switchTo().alert();
		
		Thread.sleep(2000);
		
		popUp.accept();
		
		driver.switchTo().defaultContent();
		
		driver.findElement(By.id("confirmButton")).click();
		
		Thread.sleep(3000);
		
//		driver.switchTo().alert().dismiss();
		
		Alert cancel = driver.switchTo().alert();
		
		cancel.dismiss();
		
		Thread.sleep(3000);
		
		driver.quit();
		
		
		
		
		

	}

}
