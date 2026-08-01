package testNGExamples;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

public class TestExample3 {
	
	WebDriver driver;
	
	@BeforeClass
	public void setUp() {
		
		driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));
		driver.get("https://localhost:59579/login?returnUrl=%2F");		
		
	}
	
	@Test(groups = "Regression")
	public void ncLogin() throws Exception {
//		driver.findElement(By.tagName("button")).click();
		driver.findElement(By.xpath("//button[contains(text(),'Log in')]")).click();
		Thread.sleep(4000);
	}
	
	@AfterClass
	public void tearDown() {
		driver.quit();
				
	}
	
}
