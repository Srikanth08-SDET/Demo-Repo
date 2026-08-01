package testScripts;

import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.chrome.ChromeDriver;

public class PracticeScript6 {

	public static void main(String[] args) throws Exception {
		// TODO Auto-generated method stub
		
		
//		getAttrbute() & getText() & sendKeya and Keys class.

		
		ChromeDriver driver = new ChromeDriver ();
		driver.get("https://admin-demo.nopcommerce.com/login?ReturnUrl=%2Fadmin%2F");
		
		Thread.sleep(3000);
		
		driver.findElement(By.id("Email")).clear();
		driver.findElement(By.id("Email")).sendKeys("admin@yourstore.com", Keys.TAB);
		Thread.sleep(3000);
		
		driver.findElement(By.name("Password")).sendKeys(Keys.BACK_SPACE, "admin");
		Thread.sleep(3000);
		
//		getting the text by using getText() for login button
		
		String LbuttonTxt = driver.findElement(By.tagName("button")).getText();
		System.out.println("Login button text :" +LbuttonTxt);
		
//		Set<String> attributes = driver.findElement(By.tagName("button")).getAttribute("class", "text");
//		in this above code getAttribute accepts only one argument but we gave two arguments "class' and "text" so it will not work"
//		we have to capture individually like below.		
//		If we are using Set ni import cheyyali, becasue its a java.util class.
		
		String classAtribute = driver.findElement(By.tagName("button")).getAttribute("class");
		String textAtribute = driver.findElement(By.tagName("button")).getAttribute("Text");
		System.out.println("Login button class attribute name :"+classAtribute);
		System.out.println("Login button text attribute :"+textAtribute);
		
		Thread.sleep(3000);
		driver.findElement(By.tagName("button")).sendKeys(Keys.ENTER);
		
		Thread.sleep(3000);
		
		driver.findElement(By.xpath("(//div[@id='navbarText']/descendant::a)[2]")).click();
		Thread.sleep(3000);
		
		driver.quit();
 
		
		

	}

}
