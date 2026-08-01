package testScripts;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class OldPracticeScript6 {

	public static void main(String[] args) throws Exception {
		// TODO Auto-generated method stub

		ChromeDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://admin-demo.nopcommerce.com/login?ReturnUrl=%2Fadmin%2F");
		Thread.sleep(5000);
		List<WebElement> allInputs = driver.findElements(By.xpath("//div[@class='form-fields']/descendant::input"));

		allInputs.clear();

//		WebElement email = driver.findElement(By.xpath("//div[@class='form-fields']/descendant::input"));
//
//		email.clear();

//		int count = allInputs.size();
//		
//		System.out.println(count);
//		
//		driver.findElement(By.id("Email")).clear();
//		driver.findElement(By.id("Email")).sendKeys("admin@yourstore.com");
//		driver.findElement(By.name("Password")).clear();
//		driver.findElement(By.name("Password")).sendKeys("admin");
//		Thread.sleep(5000);
//		driver.quit();
//		

	}

}
