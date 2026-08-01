package testScripts;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class PracticeScript2 {

	public static void main(String[] args) throws Exception {
		// TODO Auto-generated method stub
		
		ChromeDriver driver = new ChromeDriver ();
		driver.manage().window().maximize();
		driver.get("https://admin-demo.nopcommerce.com/login?ReturnUrl=%2Fadmin%2F");
	//	WebElement email = driver.findElement(By.name("Email"));
	//	email.clear();
	//	Thread.sleep(3000);
	//	driver.quit();
		
	// ee xPath lo 3 elements find out aiena kuda it is capturing only first element 
	// because findElement method use ches appudu yenni methods find out aiena kuda first method paina maatrame action perform chestaie
	// xpath is finding 3 locators but still findElement taking only 1 element and performing on first element only.
	// //div[@class='form-fields']/descendant::input
		
		Thread.sleep(2000);
		WebElement email = driver.findElement(By.xpath("//div[@class='form-fields']/descendant::input"));
		email.clear();
		Thread.sleep(3000);
		driver.quit();
		

	// If the xpath didn't find any element then it will through a error message, "NoSuchElementException" 
//		
//		Thread.sleep(2000);
//		WebElement email = driver.findElement(By.xpath("//div[@class='form-fields']/descendant::inpu"));
//		email.clear();
//		Thread.sleep(3000);
//		driver.quit();

		
		
		
	}

}
