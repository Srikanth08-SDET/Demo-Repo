package javaPractice;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class JavaExample4 {

	public static void main(String[] args) throws Exception {

		
//		FOR EACHLOOP NI USE CHESUKONI PROGRAM
//		LOGIN PAGE LO VIUNNA INPUT TAGS ANNINTINI OKA DAANLTO CPATURE CHESI OKKO INPUT TAGNAME NI DISPLAY CHESTUNNAM
		
		
		WebDriver driver = new ChromeDriver();
		
		driver.manage().window().maximize();
		driver.manage().timeouts().pageLoadTimeout(Duration.ofSeconds(30));
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));
		
		driver.get("https://admin-demo.nopcommerce.com/login?ReturnUrl=%2Fadmin%2F");
		
//		driver.findElements(By.xpath("//input")); 
		
		List<WebElement> allInputs = driver.findElements(By.xpath("//input"));
		
//		LOGIN PAGE LO VIUNNA INPUT TAGS ANNINTINI OKA DAANLTO CPATURE CHESI OKKO INPUT TAGNAME NI DISPLAY CHESTUNNAM
		
//		FOR EACHLOOP BELOW.
		
		for(WebElement single: allInputs) {
			String singleAttributeName = single.getAttribute("name");
			System.out.println(singleAttributeName);
			
		}
		
		Thread.sleep(5000);
		
		driver.quit();
		
		
		
	}

}
