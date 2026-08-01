package testScripts;

import java.time.Duration;

import org.openqa.selenium.chrome.ChromeDriver;

public class ManageMethod {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		ChromeDriver driver = new ChromeDriver ();
		driver.manage().window().maximize();
		
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));
		
		
		
//		browser windoe ni manage chestadi
//		and syn b/wn browser and driver
//		
//		browser ki webdriver ki madhyalo time correct ga vundali
//		anduke timeout use (timeout lo) chestunna sync cheyyadaaniki 
//		webdriver koncham fast and browser andedi koncham slow ga vuntundi kada so giving implicitlyWait 
//		WILL DISCUSS MORE ABOUT SYNCHRONIZATION CLASS In the future.
//		DURATION is from Java.time import chesam

	}

}
